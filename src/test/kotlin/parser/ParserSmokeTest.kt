package parser

import bean.Course
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ParserSmokeTest {
    @Test
    fun `saveCourse converts generated courses`() {
        val parser = object : Parser("") {
            override fun generateCourseList(): List<Course> = listOf(
                Course(
                    name = "高等数学",
                    day = 1,
                    room = "A101",
                    teacher = "张老师",
                    startNode = 1,
                    endNode = 2,
                    startWeek = 1,
                    endWeek = 16,
                    type = 0,
                    credit = 4.0f
                )
            )
        }

        assertEquals(1, parser.saveCourse(printOut = false))
    }
}
