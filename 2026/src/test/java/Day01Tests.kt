package com.pdmoore.aoc

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Tests {

    companion object {
        const val MOST_FREQUENT_IDS = false
        const val LEAST_FREQUENT_IDS = true
    }

    @Test
    fun `part 1 example`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01_example.txt")

        val actual = solvePart1(input, MOST_FREQUENT_IDS)

        assertEquals(186276, actual)
    }

    @Test
    fun `part 1 solution`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01.txt")
        val actual = solvePart1(input, MOST_FREQUENT_IDS)
        assertEquals(369234600, actual)
    }

    @Test
    fun `part 2 example`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01_example.txt")
        val actual = solvePart1(input, LEAST_FREQUENT_IDS)
        assertEquals(193050, actual)
    }

    @Test
    fun `part 2 solution`() {
        val input = PuzzleInput.asIntegerListFrom("data/day01.txt")
        val actual = solvePart1(input, LEAST_FREQUENT_IDS)
        assertEquals(449414595, actual)
    }

    private fun pairs(idCounts: MutableMap<Int, Int>, ascending: Boolean): List<Pair<Int, Int>> {
        if (ascending) {
            return idCounts.toList()
                .sortedBy { (_, count) -> count }
                .take(3)
        } else {
            return idCounts.toList()
                .sortedByDescending { (_, count) -> count }
                .take(3)
        }
    }

    private fun solvePart1(input: MutableList<Int?>, whichThreeIds: Boolean): Int {
        val idCounts: MutableMap<Int, Int> = mutableMapOf()
        for (id in input) {
            idCounts[id as Int] = idCounts.getOrDefault(id, 0) + 1
        }

        val topThreeMapped = pairs(idCounts, whichThreeIds)

        val topThree = topThreeMapped.map { it.first }
        val actual = topThree.reduceRight { i, acc -> acc * i }
        return actual
    }
}