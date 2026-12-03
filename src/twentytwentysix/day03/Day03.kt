package twentytwentysix.day03

import p
import readFile
import kotlin.math.max

typealias Square = Set<Pair<Int, Int>>

fun squareOf(
    p1: Pair<Int, Int>, p2: Pair<Int, Int>,
    p3: Pair<Int, Int>, p4: Pair<Int, Int>
): Square =
    setOf(p1, p2, p3, p4)

fun Pair<Int, Int>.toSquare(n: Int, totalSize: Int) = squareOf(
    this,
    this.copy(first = this.first, second = this.second + n),
    this.copy(first = this.first + n, second = this.second),
    this.copy(first = this.first + n, second = this.second + n)
)
    .takeIf { max(this.first, this.second) + n < totalSize }

class Day03 {
    fun getAllSquaresOfGivenSize(size: Int, totalSize: Int) =
        (0..<totalSize).flatMap { i ->
            (0..<totalSize).mapNotNull { j ->
                (i to j).toSquare(size, totalSize)
            }
        }

    fun getAllSquares(totalSize: Int) =
        (1..totalSize).flatMap { currentSize ->
            getAllSquaresOfGivenSize(currentSize, totalSize)
        }

    fun parseInput(fileName: String): Pair<List<Pair<Int, Int>>, Int> {
        val lines = readFile(fileName, 2026)
        return lines.mapIndexed { index, string -> index to string }
            .flatMap { (i, line) ->
                line.mapIndexedNotNull { j, ch -> (i to j).takeIf { '#' == ch } }
            } to lines.first().length
    }

    fun countSquares(totalSize: Int, trees: List<Pair<Int, Int>>) =
        getAllSquares(totalSize).count { trees.containsAll(it) }

    fun runPartOne() {
        val (trees, size) = parseInput("day03.txt")
        countSquares(size, trees).p()
    }
}
