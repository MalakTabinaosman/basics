package assignment



fun main() {
    val numbers = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(numbers)
}

fun getDistinctNumbers(numbers: IntArray) {
    val uniqueNumbers = numbers.toSet()
    println("The number of distinct numbers is ${uniqueNumbers.size}")
    println("The distinct numbers are: ${uniqueNumbers.joinToString(" ")}")
}