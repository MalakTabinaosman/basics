package assignment



fun main() {
    val list = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(list)
}


fun countGeneral(numbers: IntArray) {
    val frequency = mutableMapOf<Int, Int>()

    for (number in numbers) {
        frequency[number] = (frequency[number] ?: 0) + 1
    }

    for ((number, count) in frequency) {
        println("$number->$count")
    }
}