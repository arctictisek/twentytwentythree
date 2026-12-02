package twentytwentyfive.day3

import p
import readFile

class Day3 {
    fun run() {
        val input = readFile("day3.txt", 2025)
//        input.sumOf { it.findLargestJoltage().also { it.p() } }.p()
        input.sumOf { findComplexJoltage(it, 12, listOf()).also { it.p() } }.p()
    }

    fun String.findLargestJoltage(): Int {
        val digitsWithIndices = mapIndexed { index, c -> index to c.digitToInt() }
        val maxDigitWithIndex = digitsWithIndices.dropLast(1).maxBy { it.second }
        val secondDigit = digitsWithIndices.drop(maxDigitWithIndex.first + 1).maxBy { it.second }
        return 10 * maxDigitWithIndex.second + secondDigit.second
    }

    fun findComplexJoltage(line: String, leftToFind: Int, accumulated: List<Long>): Long {
        if (0 == leftToFind) return accumulated.joinToString("") { it.toString() }.toLong()
        val lineToUse = line.dropLast(leftToFind - 1)
        val biggestDigitWithIndex = lineToUse.mapIndexed { index, c -> index to c.digitToInt().toLong() }.maxBy { it.second }
        val remainingString = line.drop(biggestDigitWithIndex.first + 1)
        return findComplexJoltage(remainingString, leftToFind - 1, accumulated + biggestDigitWithIndex.second)
    }
}
