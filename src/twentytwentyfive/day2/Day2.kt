package twentytwentyfive.day2

import p
import readFile

class Day2 {
    fun run() {
        val input = readFile("day2.txt", 2025).single()
            .split(',')
            .map { it.split("-").zipWithNext().single() }
            .map { it.first.toLong() to it.second.toLong() }
        input.flatMap { it.getAllComplexInvalidIds() }.sum().p()
    }

    fun Pair<Long, Long>.getAllInvalidIds(): List<Long> {
        return (this.first..this.second).filter {
            val str = (if (it < 10) "0" else "") + it.toString()
            val (beginning, ending) = str.chunked((str.length + 1) / 2)
            beginning == ending
        }
    }

    fun Pair<Long, Long>.getAllComplexInvalidIds(): List<Long> {
        return (this.first..this.second).filter {
            val str = (if (it < 10) "0" else "") + it.toString()
            (1..(str.length + 1 / 2)).any { size ->
                str.chunked(size).toSet().filter { it != str }/*.also { "$str - $size - $it".p() }*/.size == 1
            }
        }
    }
}
