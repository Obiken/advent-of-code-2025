fun main() {
    fun part1(input: List<String>): Int {
        if (input.isEmpty()) return 0
        var counter = 0
        var position = 50
        var lineNo = 0

        input.forEach { line ->
            run {
                lineNo++
                val direction = line.take(1)
                val distance = line.substring(1).toInt().mod(100)
                if (direction == "R") position += distance
                else position -= distance
                if (position > 99) position -= 100
                if (position < 0) position += 100
                if (position == 0) counter++
            }
        }
        return counter
    }

    fun part2(input: List<String>): Int {
        if (input.isEmpty()) return 0
        var counter = 0
        var position = 50
        var lineNo = 0

        input.forEach { line ->
            run {
                lineNo++
                val direction = line.take(1)
                val distance = line.substring(1).toInt()
                if (direction == "R") position += distance
                else position -= distance
                while (position < 0) {
                    position += 100
                    if (position + distance != 100) counter++
                }
                while (position > 99) {
                    position -= 100
                    if (position != 0) counter++
                }
                if (position == 0) counter++

                println("$lineNo : $direction $distance = $position ($counter)")
            }
        }
        return counter
    }

    val test = "L68\n" +
            "L30\n" +
            "R48\n" +
            "L5\n" +
            "R60\n" +
            "L55\n" +
            "L1\n" +
            "L99\n" +
            "R14\n" +
            "L82"

    // Test if implementation meets criteria from the description, like:
    check(part1(test.lines()) == 3)

    // Or read a large test input from the `src/Day01_test.txt` file:
//    val testInput = readInput("Day01_test")
//    check(part1(testInput) == 1)

    check(part2(test.lines()) == 6)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
