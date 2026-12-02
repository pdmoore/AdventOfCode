package com.pdmoore.aoc

import com.pdmoore.aoc.PuzzleInput.asStringFrom
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day02Tests {
    @Test
    fun `part 1 first example`() {
        val map = "roygbv"
        val program = "obbvb"
        val actual = solvePart1(map, program)
        assertEquals(16, actual);
    }

    @Test
    fun `part 1 other examples`() {
        assertEquals(11, solvePart1("roygbv", "roygbv"));
        assertEquals(30, solvePart1("roygbv", "vbgyor"));
        assertEquals(35, solvePart1("roygbv", "vvvvvv"));
    }

    @Test
    fun `part 1 solution`() {
        val program = asStringFrom("data/day02.txt")
        val actual = solvePart1("roygbv", program)
        assertEquals(3337, actual)
    }

    private fun solvePart1(map: String, program: String): Int {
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
}