package twentytwentysix.day01

import p
import readFile

class Day01 {
    fun runPartOne() {
        val input = readFile("day01.txt", 2026)
        input.groupingBy { it }.eachCount().toList().sortedBy { -it.second }.take(3).map { it.first.toInt() }
            .reduce { acc, i -> acc * i }.p()
    }

    fun runPartTwo() {
        val input = readFile("day01.txt", 2026)
        input.groupingBy { it }.eachCount().toList().sortedBy { it.second }.take(3).map { it.first.toInt() }
            .reduce { acc, i -> acc * i }.p()
    }
}
