import com.github.jonpeterson.kotlin.ranges.LongRangeSet

fun main() {
    fun part1(input: List<String>): Int {
        if (input.isEmpty()) return 0
        return processAllLinesPartOne(input)
    }

    fun part2(input: List<String>): Long {
        if (input.isEmpty()) return 0
        return processAllLinesPartTwo(input)
    }

    val testInput = ("3-5\n" +
            "10-14\n" +
            "16-20\n" +
            "12-18\n" +
            "\n" +
            "1\n" +
            "5\n" +
            "8\n" +
            "11\n" +
            "17\n" +
            "32").trim().lines()

    // Test if the implementation meets criteria from the description, like:
    check(part1(testInput) == 3) { "Wrong result, got ${part1(testInput)}" }
    check(part2(testInput) == 14L) {"Wrong result, got ${part2(testInput)}"}

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}

fun processAllLinesPartOne(allLines: List<String>): Int {
    val separatorLineIndex = allLines.indexOf("")
    val freshRanges = allLines.take(separatorLineIndex).map { readLineFreshIngredients(it) }
    val ingredients = allLines.drop(separatorLineIndex + 1).map(String::toLong)

    var freshIngredientCount = 0
    ingredients.forEach { ingredient ->
        run {
            var found = false
            freshRanges.forEach {
                if (found) return@forEach
                if (it.contains(ingredient)) {
                    freshIngredientCount++;
                    found = true
                }
            };
        }
    }
    return freshIngredientCount
}

fun processAllLinesPartTwo(allLines: List<String>): Long {
    val separatorLineIndex = allLines.indexOf("")
    val freshRanges = allLines.take(separatorLineIndex).map { readLineFreshIngredients(it) }
    val freshRangesSet = LongRangeSet(freshRanges)
    var count = 0L
    freshRangesSet.forEach { range ->
        run {
            val start = range.start
            val end = range.endInclusive
            count += end - start + 1
        }
    }
    return count
}

fun readLineFreshIngredients(line: String): LongRange = line.split("-").map(String::toLong).let { (a, b) -> a..b }
