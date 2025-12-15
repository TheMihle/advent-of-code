package year2025.day05

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    val input = Path("src/year2025/day05/input.txt").readLines()

    // Converts ID ranges to List<Range> and ingredientIDs to List<Long>
    val idRanges = input.subList(0, input.indexOf(""))
        .map { it.split("-") }
        .map { Range(it.first().toLong(), it.last().toLong()) }
    val ingredientIds = input.subList(input.indexOf("") + 1, input.size).map { it.toLong() }

    println("Day 5:")
    println("Part 1, Number of available fresh ingredient IDs: ${part1(idRanges, ingredientIds)}")
    println("Part 2, Number of fresh ingredient IDs: ${part2(idRanges)}")
}

// Counts how many of the available ingredient IDs that is considered to be fresh
private fun part1(idRanges: List<Range>, ingredientIds: List<Long>): Long {
    var numberOfFreshIngredientIds = 0L
    for (ingredientId in ingredientIds) {
        for (idRange in idRanges) {
            if (ingredientId in idRange.from..idRange.to) {
                numberOfFreshIngredientIds++
                break
            }
        }
    }
    return numberOfFreshIngredientIds
}

// Counts how many ingredient IDs is considered to be fresh according to the ranges
private fun part2(unmergedIdRanges: List<Range>): Long {
    var idRanges = unmergedIdRanges.toMutableList()

    // TODO: Would be faster if using a method that didn't use so many loops
    var changed = true
    while (changed) {
        changed = false
        for (idRange1 in idRanges) {
            for (idRange2 in idRanges) {
                if (idRange1 === idRange2) continue
                if (idRange1.from in idRange2.from..idRange2.to) {
                    idRange1.from = idRange2.from
                    changed = true
                }
                if (idRange1.to in idRange2.from..idRange2.to) {
                    idRange1.to = idRange2.to
                    changed = true
                }
            }
        }
        idRanges = idRanges.distinct().toMutableList() // Refresh set to remove duplicates
    }

    return idRanges.sumOf { it.to - (it.from - 1)}
}

data class Range(var from: Long, var to: Long)