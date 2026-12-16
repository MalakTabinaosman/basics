package assignment

fun main() {
    val numbers = intArrayOf(8, 0, 1, 5)
    println(getMin(numbers))
}

fun getMin(list: IntArray): Int {
    var min = list[0]
    for (numbers in list) {
        if (numbers < min) min = numbers
    }
    return min
}