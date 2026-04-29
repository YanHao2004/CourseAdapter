import bean.Course
import parser.Parser

fun main() {
    val parser = object : Parser("") {
        override fun generateCourseList(): List<Course> = listOf(
            Course(
                name = "Advanced Mathematics",
                day = 1,
                room = "A101",
                teacher = "Teacher Zhang",
                startNode = 1,
                endNode = 2,
                startWeek = 1,
                endWeek = 16,
                type = 0,
                credit = 4.0f
            )
        )
    }

    println("CourseAdapter smoke app imported ${parser.saveCourse(printOut = false)} course(s).")
}
