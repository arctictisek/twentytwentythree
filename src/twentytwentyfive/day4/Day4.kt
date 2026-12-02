package twentytwentyfive.day4

import p
import readFile
import kotlin.math.abs

data class Point(val x: Int, val y: Int) {
    fun numberOfAdjacentPointsInList(otherPoints: List<Point>): Int {
        val horizontalPoints = otherPoints.count { it.x == this.x && (abs(it.y - this.y) == 1) }
        val verticalPoints = otherPoints.count { it.y == this.y && (abs(it.x - this.x) == 1) }
        val diagonalPoints = otherPoints.count { it.x != this.x && it.y != this.y && (abs(it.x - this.x) == 1)  && abs(it.y - this.y) == 1 }
        return verticalPoints + diagonalPoints + horizontalPoints
    }

}

class Day4 {
    fun run() {
        val input = readFile("day4.txt", 2025)
        val rollsLocations = input.flatMapIndexed { y, line ->
            line.mapIndexed { x, c ->
                if ('@' == c) Point(x, y) else null
            }
        }.filterNotNull()
//        rollsLocations.count { it.numberOfAdjacentPointsInList(rollsLocations) < 4 }.p()
        val reduction = iterate(rollsLocations)
        (rollsLocations.size - reduction.size).p()
    }

    fun reduceRolls(rollsLocations: List<Point>): List<Point> = rollsLocations - rollsLocations.filter { it.numberOfAdjacentPointsInList(rollsLocations) < 4 }
        .toSet()
    fun iterate(rolls: List<Point>): List<Point> {
        val reduced = reduceRolls(rolls)
        return if (reduced.size == rolls.size) reduced
        else iterate(reduced)
    }
}
