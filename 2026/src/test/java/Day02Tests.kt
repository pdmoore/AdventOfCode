package com.pdmoore.aoc

import com.pdmoore.aoc.PuzzleInput.asStringFrom
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day02Tests {
    @Test
    fun `part 1 first example`() {
        val map = "roygbv"
        val program = "obbvb"
        val actual = solvePart1(program)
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
        val program = asStringFrom("data/day02.txt")
        val actual = solvePart1(program)
        assertEquals(3337, actual)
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
}