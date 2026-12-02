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

    private fun solvePart1(input: MutableList<Int?>, sortOrder: Boolean): Int {
        val idCounts: MutableMap<Int, Int> = mutableMapOf()
        for (id in input) {
            idCounts[id as Int] = idCounts.getOrDefault(id, 0) + 1
        }

        return topThreeIdCountPairs(idCounts, sortOrder)
            .map { it.first }
            .reduceRight { i, acc -> acc * i }
    }

    private fun topThreeIdCountPairs(idCounts: MutableMap<Int, Int>, ascending: Boolean): List<Pair<Int, Int>> {
        val comparator = if (ascending == MOST_FREQUENT_IDS) {
            compareByDescending<Pair<Int, Int>> { (_, count) -> count }
        } else {
            compareBy<Pair<Int, Int>> { (_, count) -> count }
        }

        return idCounts.toList()
            .sortedWith(comparator)
            .take(3)
    }
}