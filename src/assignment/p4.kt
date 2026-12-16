package assignment


fun main() {
    val list = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(list))
}

fun calculateEven(list: IntArray): Int {
    var sum = 0
    for (number in list) {
        if (number % 2 == 0) sum += number
    }
    return sum
}
