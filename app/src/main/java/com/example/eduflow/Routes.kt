object Routes {

    // Auth
    const val Register = "register"
    const val Login = "login"

    // Dashboard
    const val Dashboard = "dashboard"

    // Department
    const val Departments = "departments"
    const val AddDepartment = "add_department"

    // Program
    private const val ProgramsRoute = "programs/{deptId}"
    private const val AddProgramRoute = "add_program/{deptId}"
    fun programs(deptId: Int) = ProgramsRoute.replace("{deptId}", deptId.toString())
    fun addProgram(deptId: Int) = AddProgramRoute.replace("{deptId}", deptId.toString())

    // Semester
    private const val SemestersRoute = "semesters/{programId}"
    private const val AddSemesterRoute = "add_semester/{programId}"
    fun semesters(programId: Int) = SemestersRoute.replace("{programId}", programId.toString())
    fun addSemester(programId: Int) = AddSemesterRoute.replace("{programId}", programId.toString())

    // Section
    private const val SectionsRoute = "sections/{semesterId}"
    private const val AddSectionRoute = "add_section/{semesterId}"
    fun sections(semesterId: Int) = SectionsRoute.replace("{semesterId}", semesterId.toString())
    fun addSection(semesterId: Int) = AddSectionRoute.replace("{semesterId}", semesterId.toString())

    // Faculty
    private const val FacultyListRoute = "faculty/{departmentId}/{programId}"
    private const val AddFacultyRoute = "add_faculty/{departmentId}/{programId}"

    fun facultyList(departmentId: Int, programId: Int) =
        FacultyListRoute
            .replace("{departmentId}", departmentId.toString())
            .replace("{programId}", programId.toString())

    fun addFaculty(departmentId: Int, programId: Int) =
        AddFacultyRoute
            .replace("{departmentId}", departmentId.toString())
            .replace("{programId}", programId.toString())


    // Subject
    private const val SubjectListRoute = "subjects/{departmentId}/{programId}"
    private const val AddSubjectRoute = "add_subject/{departmentId}/{programId}"
    fun subjectList(departmentId: Int, programId: Int) =
        SubjectListRoute
            .replace("{departmentId}", departmentId.toString())
            .replace("{programId}", programId.toString())

    fun addSubject(departmentId: Int, programId: Int) =
        AddSubjectRoute
            .replace("{departmentId}", departmentId.toString())
            .replace("{programId}", programId.toString())

    // Timetable
    private const val GenerateTimetableRoute = "generate_timetable/{sectionId}"
    private const val ViewTimetableRoute = "view_timetable/{sectionId}"
    fun generateTimetable(sectionId: Int) = GenerateTimetableRoute.replace("{sectionId}", sectionId.toString())
    fun viewTimetable(sectionId: Int) = ViewTimetableRoute.replace("{sectionId}", sectionId.toString())
}
