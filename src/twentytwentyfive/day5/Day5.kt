package twentytwentyfive.day5

import p
import readFileToString
import kotlin.collections.chunked
import kotlin.collections.zipWithNext
import kotlin.math.max

data class IngredientDatabase(
    val ranges: List<LongRange>,
    val ingredients: List<Long>
) {
    companion object {
        fun fromString(input: String) =
            input.split("\n\n").zipWithNext()
                .map { (ranges, ingredients) ->
                    ranges.split("\n") to ingredients.split("\n")
                }
                .map { (ranges, ingredients) ->
                    ranges.filter { it.isNotBlank() } to ingredients.filter { it.isNotBlank() }
                }
                .map { (ranges, ingredients) ->
                    ranges.map {
                        it.split("-").map { it.toLong() }.zipWithNext().single()
                            .let { (start, end) -> LongRange(start, end) }
                    } to
                            ingredients.map { it.trim().toLong() }
                }.single().let { (ranges, ingredients) -> IngredientDatabase(ranges, ingredients) }
    }

    private fun Long.isIngredientFresh() = ranges.any { this in it }

    fun countFreshIngredients() = ingredients.count { it.isIngredientFresh() }
    fun countFreshIds() =
        ranges.fold(setOf<Long>()) { acc, range -> acc.union(range.toSet()).also { "$range - ${it.size}".p() } }.size
}


class Day5 {
    fun run() {
        val input = readFileToString("day5.txt", 2025)
        val parsedInput = IngredientDatabase.fromString(input)
//        parsedInput.countFreshIngredients().p()
//        parsedInput.countFreshIds().p()
//        val r = listOf(1L..4L, 2L..3L, 5L..8L, 10L..15L, 12L..16L, 13L..14L)
        val orderedInput = parsedInput.ranges.sortedBy { it.first }
//        orderedInput.p()
//        orderedInput.chunked(2).flatMap { it.zipWithNext().single().combine() }.p()
        parsedInput.ranges.size.p()
        val reduced = fullReduce(orderedInput)
        reduced.p()
        reduced
            .map { 1L + it.last - it.first }.sum().p()
    }
}

fun iterate(ranges: List<LongRange>): List<LongRange> {
    val iterated = ranges.chunked(2).flatMap {
        if (2 == it.size)
            it.zipWithNext().single().combine()
        else it
    }
    return if (ranges.size % 2 == 1 && ranges.size > 2) {
        iterated.dropLast(2) + iterated.takeLast(2).zipWithNext().single().combine()
    } else iterated
}

fun fullReduce(ranges: List<LongRange>): List<LongRange> {
    val reduced = iterate(ranges)
    ". . . - $ranges ---- $reduced".p()
    if (reduced.size != ranges.size) return fullReduce(reduced) else return ranges
}

fun Pair<LongRange, LongRange>.combine(): List<LongRange> {
    val ordered = listOf(first, second).sortedBy { it.first }
    return if (ordered.last().first <= ordered.first().last + 1)
        listOf(LongRange(ordered.first().first, max(ordered.last().last, ordered.first().last))) else
        ordered
}
