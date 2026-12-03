package twentytwentysix.day02

import p
import readFile


class Day02 {
    private val colours = "roygbv"
    private val input = readFile("day02.txt", 2026).single()

    fun Char.distanceTo(other: Char): Int {
        val i = colours.indexOf(this)
        val newIndex = if (i == colours.length - 1) 0 else (1 + i)
        return if (colours[newIndex] == other) 1 else 1 + colours[newIndex].distanceTo(other)
    }

    fun String.getDistancesSum() =
        ("r$this").zipWithNext().sumOf { it.first.distanceTo(it.second) }

    fun String.sortColours() = this.toCharArray().toList().sortedBy { "rvbgyo".indexOf(it) }.joinToString("")

    fun runPartOne() {
        input.getDistancesSum().p()
    }

    fun runPartTwo() {
        input.sortColours().getDistancesSum().p()
    }
}
