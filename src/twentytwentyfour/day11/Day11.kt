package twentytwentyfour.day11

import p

class Day11 {
    companion object {
        const val SIMPLE_INPUT = "125 17"
        const val INPUT = "2 54 992917 5270417 2514 28561 0 990"
    }

    fun run() {
        val inputList = parse(INPUT)
        iterateNtimes(inputList, 25).size.p()
    }

    fun iterate(input: List<Long>): List<Long> =
        input.flatMap { current ->
            when {
                0L == current -> listOf(1L)
                current.toString().hasEvenNumberOfDigits() -> current.toString().length.let { length ->
                    listOf(
                        current.toString().substring(0, length / 2).toLong(),
                        current.toString().substring(length / 2).toLong()
                    )
                }
                else -> listOf(current * 2024)
            }
        }

    tailrec fun iterateNtimes(input: List<Long>, n: Int): List<Long> =
        if (0 == n) input else {
            n.p()
            iterateNtimes(iterate(input), n - 1)
        }

    fun parse(input: String) = input.split(" ").map { it.toLong() }
    fun parseToMap(input: String) = parse(input).groupingBy { it }.eachCount()

    private fun String.hasEvenNumberOfDigits() = 0 == length % 2

    fun iterate(input: Long, cache: Map<Long, List<Long>>): Pair<Map<Long, Int>, Map<Long, List<Long>>> {
        if (cache.containsKey(input)) return cache[input]!!.groupingBy { it }.eachCount() to cache
        else {
            val result = when {
                0L == input -> listOf(1L)
                input.toString().hasEvenNumberOfDigits() -> input.toString().length.let { length ->
                    listOf(
                        input.toString().substring(0, length / 2).toLong(),
                        input.toString().substring(length / 2).toLong()
                    )
                }
                else -> listOf(input * 2024)
            }
            return result.groupingBy { it }.eachCount() to cache + (input to result)
        }
    }
}
