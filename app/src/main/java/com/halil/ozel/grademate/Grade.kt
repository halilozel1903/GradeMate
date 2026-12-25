package com.halil.ozel.grademate

/** A letter grade and the lowest average, in hundredths of a point, that earns it. */
enum class LetterGrade(val minimum: Int) {
    AA(90_00),
    BA(85_00),
    BB(80_00),
    CB(70_00),
    CC(60_00),
    DC(50_00),
    DD(40_00),
    FF(0),
}

/** [hundredths] is the average times 100. Whole numbers keep the limits between grades exact. */
data class Grade(val hundredths: Int) {
    val average: Double get() = hundredths / 100.0
    val letter: LetterGrade get() = LetterGrade.entries.first { hundredths >= it.minimum }
}

/** Weighs two grades from 0 to 100. The final gets the weight that the midterm leaves over. */
fun calculateGrade(midterm: Int, final: Int, midtermWeight: Int): Grade {
    require(midterm in 0..100 && final in 0..100) { "Grades must be between 0 and 100" }
    require(midtermWeight in 0..100) { "The weight must be between 0 and 100" }
    return Grade(midterm * midtermWeight + final * (100 - midtermWeight))
}
