/**
 * Grade Calculator Program
 *
 * Reads a CSV file containing student marks,
 * computes averages and grades,
 * and writes the results to a new CSV file.
 *
 * Author: Temtsa Tecco-Munoh
 * Date: 28/02/2026
 */

import java.io.File

/**
 * Represents a student and their subject marks.
 *
 * @property name Name of the student.
 * @property subjectMarks List of marks obtained in subjects.
 */
data class Student(
    val name: String,
    val subjectMarks: List<Double>,
) {

    /**
     * Average score across all subjects.
     */
    val average: Double
        get() = subjectMarks.average()

    /**
     * Letter grade calculated from the average score.
     *
     * Scale:
     * - A: > 80
     * - B: > 60
     * - C: > 50
     * - D: > 35
     * - F: ≤ 35
     */
    val grade: Char
        get() = when {
            average > 80 -> 'A'
            average > 60 -> 'B'
            average > 50 -> 'C'
            average > 35 -> 'D'
            else -> 'F'
        }
}

/**
 * Converts a portion of a string list into a list of Double values.
 *
 * Empty strings are converted to 0.0.
 *
 * @param list The list of string values (CSV row).
 * @param start The starting index (inclusive).
 * @param end The ending index (exclusive).
 * @return A mutable list of Double values.
 */
fun splitList(list: List<String>, start : Int, end : Int): MutableList<Double> {
    val result = mutableListOf<Double>()
    for(i in start until end){
        if (list[i]=="")
            result.add(0.toDouble())
        else
            result.add(list[i].toDouble())
    }
    return result
}

/**
 * Entry point of the grade calculator program.
 *
 * @param args Command-line arguments:
 * args[0] → input CSV file path
 * make sure it is of the form :
 * name,subject1,subject2,...,subjectn,grade
 * val1,val2,...,valn,   note: the comma at the end here is necessary to have right output.
 * If you used Excel or sheets you won't have to worry about this if you put the header correctly
 *
 * args[1] → output CSV file path
 *
 * If output file cannot be written, defaults to "graded_marks".
 */
fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("please add arguments")
        return
    }
    val rows = File(args[0]).readLines()
    var data = rows[0]
    val students = mutableListOf<Student>()
    for(i in 1 until rows.size ){
        val columns = rows[i].split(",")
        students.add(Student(columns[0],splitList(columns,1,columns.size-1)))
    }
    for (student in students){

        data = data.plus(
            "\n"
                + student.name + ","
                + student.subjectMarks.joinToString(",") { "$it" } + ","
                + student.grade
        )

    }
    try {
        File(args[1]).writeText(data)
    }
    catch (e: Exception){
        File("graded_marks.csv").writeText(data)
    }
}