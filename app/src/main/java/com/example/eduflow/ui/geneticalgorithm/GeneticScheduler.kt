package com.example.eduflow.ui.geneticalgorithm

import com.example.eduflow.data.local.entity.FacultyEntity
import com.example.eduflow.data.local.entity.SubjectEntity
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import kotlin.random.Random

data class Chromosome(
    val slots: List<TimetableSlotEntity>,
    var fitness: Double = 0.0
)

object FitnessEvaluator {

    fun evaluate(chromosome: Chromosome, faculties: List<FacultyEntity>): Double {
        var score = 1000.0

        val facultyHoursPerDay = mutableMapOf<Pair<Int, Int>, Int>() // (facultyId, day) -> count
        val facultySchedule = mutableSetOf<Triple<Int, Int, Int>>() // (facultyId, day, hour)
        val lastHourForFaculty = mutableMapOf<Pair<Int, Int>, Int>() // (facultyId, day) -> last hour
        val lastSubjectPerFaculty = mutableMapOf<Pair<Int, Int>, Int>() // (facultyId, day) -> last subjectId
        val subjectPerDay = mutableMapOf<Pair<Int, Int>, MutableSet<Int>>() // (sectionId, day) -> set of subjectIds

        chromosome.slots.forEach { slot ->
            val key = Triple(slot.facultyId, slot.dayOfWeek, slot.hour)
            // Conflict: same faculty in same slot
            if (!facultySchedule.add(key)) score -= 100

            // Count faculty hours per day
            val dayKey = slot.facultyId to slot.dayOfWeek
            facultyHoursPerDay[dayKey] = (facultyHoursPerDay[dayKey] ?: 0) + 1

            // Penalize same faculty teaching > 4 per day
            if (facultyHoursPerDay[dayKey]!! > 4) score -= 30 * (facultyHoursPerDay[dayKey]!! - 4)

            // Penalize consecutive subject slots for same faculty
            val lastSubject = lastSubjectPerFaculty[dayKey]
            if (lastSubject != null && lastSubject == slot.subjectId) score -= 50

            lastSubjectPerFaculty[dayKey] = slot.subjectId

            // Penalize consecutive hours (soft)
            val lastHour = lastHourForFaculty[dayKey]
            if (lastHour != null && slot.hour == lastHour + 1) score -= 10
            lastHourForFaculty[dayKey] = slot.hour

            // 🚨 New rule: No same subject on the same day
            val subjDayKey = slot.sectionId to slot.dayOfWeek
            val subjectsToday = subjectPerDay.getOrPut(subjDayKey) { mutableSetOf() }
            if (slot.subjectId in subjectsToday) {
                // Heavy penalty to forbid repeating same subject same day
                score -= 200
            } else {
                subjectsToday.add(slot.subjectId)
            }
        }

        return score.coerceAtLeast(0.0)
    }
}

object GeneticScheduler {
    private const val POPULATION_SIZE = 50
    private const val GENERATIONS = 200
    private const val MUTATION_RATE = 0.1
    private const val HOURS_PER_DAY = 6
    private const val DAYS = 6
    private const val LUNCH_HOUR = 3

    fun generate(sectionId: Int, subjects: List<SubjectEntity>, faculties: List<FacultyEntity>): List<TimetableSlotEntity> {
        if (subjects.isEmpty() || faculties.isEmpty()) return emptyList()

        var population = MutableList(POPULATION_SIZE) { randomChromosome(sectionId, subjects, faculties) }

        repeat(GENERATIONS) {
            population.forEach { it.fitness = FitnessEvaluator.evaluate(it, faculties) }
            val sorted = population.sortedByDescending { it.fitness }
            val newPop = mutableListOf<Chromosome>()

            // Elitism: keep top 2
            newPop.add(sorted[0])
            newPop.add(sorted[1])

            while (newPop.size < POPULATION_SIZE) {
                val parent1 = tournamentSelection(population)
                val parent2 = tournamentSelection(population)
                var child = crossover(parent1, parent2)
                if (Random.nextDouble() < MUTATION_RATE) child = mutate(child, faculties)
                newPop.add(child)
            }
            population = newPop
        }

        return population.maxByOrNull { it.fitness }?.slots ?: emptyList()
    }

    private fun randomChromosome(sectionId: Int, subjects: List<SubjectEntity>, faculties: List<FacultyEntity>): Chromosome {
        val slots = mutableListOf<TimetableSlotEntity>()
        val facultyLastHour = mutableMapOf<Int, Int>()
        val facultyDayCount = mutableMapOf<Pair<Int, Int>, Int>()
        var day = 0
        var hour = 0

        // Create a pool of all subject lectures (randomized)
        val subjectPool = subjects.flatMap { subject ->
            List(subject.lectureHoursPerWeek) { subject }
        }.shuffled()

        subjectPool.forEach { subject ->
            // Skip lunch hour
            if (hour == LUNCH_HOUR) hour++

            val availableFaculties = faculties.shuffled().filter {
                val dayKey = it.id to day
                (facultyLastHour[it.id] != hour - 1) && (facultyDayCount.getOrDefault(dayKey, 0) < 4)
            }
            val faculty = if (availableFaculties.isNotEmpty()) availableFaculties.random() else faculties.random()

            slots.add(
                TimetableSlotEntity(
                    sectionId = sectionId,
                    subjectId = subject.id,
                    facultyId = faculty.id,
                    dayOfWeek = day,
                    hour = hour
                )
            )

            facultyLastHour[faculty.id] = hour
            val dayKey = faculty.id to day
            facultyDayCount[dayKey] = (facultyDayCount[dayKey] ?: 0) + 1

            hour++
            if (hour >= HOURS_PER_DAY) { hour = 0; day++ }
            if (day >= DAYS) day = 0
        }

        return Chromosome(slots)
    }

    private fun tournamentSelection(population: List<Chromosome>): Chromosome {
        val k = 5
        return (1..k).map { population.random() }.maxByOrNull { it.fitness }!!
    }

    private fun crossover(p1: Chromosome, p2: Chromosome): Chromosome {
        if (p1.slots.isEmpty()) return p2
        if (p2.slots.isEmpty()) return p1
        val cut = p1.slots.size / 2
        val childSlots = p1.slots.take(cut) + p2.slots.drop(cut)
        return Chromosome(childSlots)
    }

    private fun mutate(chromosome: Chromosome, faculties: List<FacultyEntity>): Chromosome {
        val slots = chromosome.slots.toMutableList()
        if (slots.isEmpty() || faculties.isEmpty()) return chromosome

        val idx = slots.indices.random()
        val newFaculty = faculties.random()
        slots[idx] = slots[idx].copy(facultyId = newFaculty.id)
        return Chromosome(slots)
    }
}
