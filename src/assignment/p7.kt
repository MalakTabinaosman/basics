package assignment



fun main() {
    val numbers = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    reverseArray(numbers)
}

fun reverseArray(numbers: IntArray) {
    for (i in numbers.size - 1 downTo 0) {
        print("${numbers[i]} ")
    }
}