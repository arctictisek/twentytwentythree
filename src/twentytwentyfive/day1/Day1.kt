package twentytwentyfive.day1

import p
import readFile

class Day1 {

    var zeros = 0
    fun run() {
//        val input = readFile("twentytwentyfive.day1.txt", 2025)
//        val realInput = input.map { toDirectionAndNumber(it) }
//        val res = realInput.fold((50 to 0), { acc, line ->
//            val newPos = moveDial(acc.first, line).also { it.p() }
//            newPos to (if (0 == newPos) acc.second + 1 else acc.second)
//        })
//        res.p()

        val input = readFile("day1.txt", 2025)
        val realInput = input.map { toDirectionAndNumber(it) }
        val res = realInput.fold((50), { acc, line ->
            moveDialRec(acc, line).also {
                it.p()
                if (0 == it) ++zeros
            }
        })
//        res.p()
        zeros.p()
    }

    fun toDirectionAndNumber(line: String) = line[0].toString() to line.substring(1).toInt()
    fun moveDial(initPos: Int, line: Pair<String, Int>): Int {
        val newPos = if ("R" == line.first) (initPos + line.second) else (initPos - line.second)
        return if (newPos >= 0)
            newPos % 100
        else
            (100 + (newPos % 100)) % 100
    }


    fun moveDialRec(initPos: Int, line: Pair<String, Int>): Int {
        return if (0 == line.second) initPos.also { if (0 == initPos) ++zeros }
        else {
            if (line.first == "R") moveDialRec((initPos + 1).sanitise(), line.copy(second = line.second - 1))
            else moveDialRec((initPos - 1).sanitise(), line.copy(second = line.second - 1))
        }
    }

    fun Int.sanitise() = when {
        100 == this -> 0
        -1 == this -> 99
        else -> this
    }

}
