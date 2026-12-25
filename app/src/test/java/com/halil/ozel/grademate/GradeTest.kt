package com.halil.ozel.grademate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class GradeTest {

    @Test
    fun fullMarksAreAnAaForEveryWeight() {
        for (weight in 0..100) {
            assertEquals(LetterGrade.AA, calculateGrade(100, 100, weight).letter)
        }
    }

    @Test
    fun limitsBelongToTheHigherGrade() {
        val limits = mapOf(
            90 to LetterGrade.AA, 89 to LetterGrade.BA, 85 to LetterGrade.BA, 84 to LetterGrade.BB,
            80 to LetterGrade.BB, 79 to LetterGrade.CB, 70 to LetterGrade.CB, 69 to LetterGrade.CC,
            60 to LetterGrade.CC, 59 to LetterGrade.DC, 50 to LetterGrade.DC, 49 to LetterGrade.DD,
            40 to LetterGrade.DD, 39 to LetterGrade.FF, 0 to LetterGrade.FF,
        )
        limits.forEach { (points, letter) ->
            assertEquals("$points", letter, calculateGrade(points, points, 40).letter)
        }
    }

    @Test
    fun weightsBothGrades() {
        val grade = calculateGrade(midterm = 70, final = 85, midtermWeight = 40)
        assertEquals(79.0, grade.average, 0.0)
        assertEquals(LetterGrade.CB, grade.letter)
    }

    @Test
    fun rejectsGradesOutsideTheScale() {
        assertThrows(IllegalArgumentException::class.java) { calculateGrade(101, 50, 40) }
        assertThrows(IllegalArgumentException::class.java) { calculateGrade(50, -1, 40) }
    }
}
