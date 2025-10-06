package com.example.eduflow.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.example.eduflow.data.local.entity.TimetableSlotEntity
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

object TimetableExporter {

    // ---------------- CSV ----------------
    fun exportToCsv(context: Context, slots: List<TimetableSlotEntity>, sectionId: Int) {
        val filename = "timetable_section_${sectionId}.csv"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val resolver = context.contentResolver
            val contentValues = ContentValues().apply {
                put(MediaStore.Downloads.DISPLAY_NAME, filename)
                put(MediaStore.Downloads.MIME_TYPE, "text/csv")
                put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            }

            val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
            uri?.let {
                resolver.openOutputStream(it)?.use { out -> writeCsv(out, slots) }
            }
        } else {
            val path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(path, filename)
            FileOutputStream(file).use { writeCsv(it, slots) }
        }
    }

    private fun writeCsv(out: OutputStream, slots: List<TimetableSlotEntity>) {
        out.bufferedWriter().use { writer ->
            writer.write("Day,Hour,FacultyId,SubjectId,SectionId\n")
            slots.forEach { slot ->
                writer.write("${slot.dayOfWeek},${slot.hour},${slot.facultyId},${slot.subjectId},${slot.sectionId}\n")
            }
        }
    }

    // ---------------- PDF ----------------
    fun exportToPdf(context: Context, slots: List<TimetableSlotEntity>, sectionId: Int) {
        val filename = "timetable_section_${sectionId}.pdf"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val resolver = context.contentResolver
            val contentValues = ContentValues().apply {
                put(MediaStore.Downloads.DISPLAY_NAME, filename)
                put(MediaStore.Downloads.MIME_TYPE, "application/pdf")
                put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            }

            val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
            uri?.let {
                resolver.openOutputStream(it)?.use { out -> writePdf(out, slots) }
            }
        } else {
            val path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(path, filename)
            FileOutputStream(file).use { writePdf(it, slots) }
        }
    }

    private fun writePdf(out: OutputStream, slots: List<TimetableSlotEntity>) {
        val pdf = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdf.startPage(pageInfo)
        val canvas = page.canvas
        val paint = android.graphics.Paint()
        paint.textSize = 14f

        var y = 50f
        canvas.drawText("Timetable", 50f, y, paint)
        y += 30f

        slots.forEach { slot ->
            canvas.drawText(
                "Day ${slot.dayOfWeek + 1}, Hour ${slot.hour + 1} → Faculty ${slot.facultyId}, Subject ${slot.subjectId}",
                50f, y, paint
            )
            y += 20f
        }

        pdf.finishPage(page)
        pdf.writeTo(out)
        pdf.close()
    }
}
