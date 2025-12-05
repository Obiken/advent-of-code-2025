fun main() {
    fun isInvalidId(id: Int): Boolean {
        var invalid = false
        val digits = id.toString()
        for (i in 1..digits.length) {
            val check = digits.take(i )
            val remainder = digits.drop(i)
            if (remainder.isNotEmpty() && check == remainder) {
                invalid = true
            }
        }
        return invalid
    }

    fun part1(input: List<String>): Int {
        if (input.isEmpty()) return 0
        var invalidIds = 0
        input.forEach { line ->
            run {
                val (start, end) = line.split("-").map { it.toInt() }
                if (start <= end) {
                    for (i in start..end) {
                        if (isInvalidId(i)) invalidIds++
                    }
                }
            }
        }
        return invalidIds
    }

    fun part2(input: List<String>): Int {
        if (input.isEmpty()) return 0
        return input.count()
    }

    val testInput = "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124".trim().split(",")

    // Test if the implementation meets criteria from the description, like:
    check(part1(testInput) == 1227775554) {"Wrong result, got ${part1(testInput)}"}
    check(part2(testInput) == 4) {"Wrong result, got ${part2(testInput)}"}

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
