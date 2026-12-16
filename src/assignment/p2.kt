package assignment


fun main() {
    val numbers = intArrayOf(1, 9, 0, 5, 4, 2)
    println(getSecondSmallest(numbers))
}

fun getSecondSmallest(List: IntArray): Int {
    var firstSmallestNumber = List[0]
    var secondSmallestNumber = Int.MAX_VALUE
    for (numbers in List) {
        if (numbers < firstSmallestNumber) {
            secondSmallestNumber = firstSmallestNumber
            firstSmallestNumber = numbers
        } else if (numbers > firstSmallestNumber && numbers < secondSmallestNumber) {
            secondSmallestNumber = numbers
        }
    }
    return secondSmallestNumber
}