package com.pdmoore.aoc

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Tests {

    @Test
    fun `part 1 example`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01_example.txt")

        val actual = solvePart1(input)

        assertEquals(186276, actual)
    }

    @Test
    fun `part 1 solution`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01.txt")
        val actual = solvePart1(input)
        assertEquals(369234600, actual)
    }

    @Test
    fun `part 2 example`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01_example.txt")
        val actual = solvePart2(input)
        assertEquals(193050, actual)
    }

    @Test
    fun `part 2 solution`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01.txt")
        val actual = solvePart2(input)
        assertEquals(449414595, actual)
    }


    private fun solvePart2(input: MutableList<Int>): Int {
        val idCounts: MutableMap<Int, Int> = mutableMapOf()
        for (id in input) {
            idCounts[id as Int] = idCounts.getOrDefault(id, 0) + 1
        }

        val topThreeMapped = idCounts.toList()
            .sortedBy { (_, count) -> count }
            .take(3)

        val topThree = topThreeMapped.map { it.first }
        val actual = topThree.reduceRight { i, acc -> acc * i }
        return actual
    }

    private fun solvePart1(input: MutableList<Int?>): Int {
        val idCounts: MutableMap<Int, Int> = mutableMapOf()
        for (id in input) {
            idCounts[id as Int] = idCounts.getOrDefault(id, 0) + 1
        }

        val topThreeMapped = idCounts.toList()
            .sortedByDescending { (_, count) -> count }
            .take(3)

        val topThree = topThreeMapped.map { it.first }
        val actual = topThree.reduceRight { i, acc -> acc * i }
        return actual
    }
}