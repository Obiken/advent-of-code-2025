fun main() {
    fun part1(input: List<String>): Int {
        if (input.isEmpty()) return 0
        return input.count()
    }

    fun part2(input: List<String>): Int {
        if (input.isEmpty()) return 0
        return input.count()
    }

    val testInput = "A1\nB2\nC3".trim().lines()

    // Test if the implementation meets criteria from the description, like:
    check(part1(testInput) == 18) {"Wrong result, got ${part1(testInput)}"}
    check(part2(testInput) == 4) {"Wrong result, got ${part2(testInput)}"}

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
