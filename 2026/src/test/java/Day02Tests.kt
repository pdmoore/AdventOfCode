package com.pdmoore.aoc

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day02Tests {
    @Test
    fun `part 1 first example`() {
        val actual = solvePart1("obbvb")
        assertEquals(16, actual);
    }

    @Test
    fun `part 1 other examples`() {
        assertEquals(11, solvePart1("roygbv"));
        assertEquals(30, solvePart1("vbgyor"));
        assertEquals(35, solvePart1("vvvvvv"));
    }

    @Test
    fun `part 1 solution`() {
        val program = PuzzleInput.asStringFrom("data/day02.txt")
        val actual = solvePart1(program)
        assertEquals(3337, actual)
    }

    @Test
    fun `part 2 examples`() {
        assertEquals(32, solvePart2("rybryb"))
        assertEquals(33, solvePart2("vrvbvg"))
        assertEquals(55, solvePart2("groovyyoyo"))
        assertEquals(103, solvePart2("roygbvroygbvroygbv"))
    }

    @Test
    fun `part 2 solution`() {
        val program = PuzzleInput.asStringFrom("data/day02.txt")
        val actual = solvePart2(program)
        assertEquals(5539, actual)
    }

    private fun solvePart1(program: String): Int {
        val map = "roygbv"
        var index = 0;
        var distance = 0

        program.forEach { instruction ->
            do {
                distance += 1
                index = (index + 1) % map.length
            } while (map[index] != instruction)
        }
        return distance
    }

    private fun solvePart2(program: String): Int {

        // sort incoming programinto rvbgyo groupings
//        val sortedProgram =program.groupBy { it }
//            .values.joinToString("") { it.joinToString("")}

//        val charComparator = Comparator<Char> { a, b ->
//            val charOrder1  = colorValue(a)
//            val charOrder2 = colorValue(b)
//            charOrder1.compareTo(charOrder2)
//        }
//        val sortedProgram = program.toCharArray()
//            .sortedWith(charComparator)
//            .joinToString("")

        val sortedProgramChars = program.toCharArray()
        var sortedProgram = ""
        val grabCharsInThisOrder = "rvbgyo"
        grabCharsInThisOrder.forEach { mapChar ->
            sortedProgramChars.forEach {
                if (it == mapChar) {
                    sortedProgram += mapChar
                }
            }
        }

//        return solvePart1("rrbbyy")
        return solvePart1(sortedProgram)
    }

//    private fun colorValue(a: Char): Int {
//        when (a) {
//            'r' -> return 1
//            'o' -> return 2
//            'y' -> return 3
//            'g' -> return 4
//            'b' -> return 5
//            'v' -> return 6
//        }
//        return TODO("Provide the return value")
//    }


}