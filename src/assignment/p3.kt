package assignment



fun main() {
    val list =listOf(8, 0, 1, 5)
    containsValue(list, 1)
}
fun containsValue(list: List<Int>, target: Int) = println(if (target in list) "Yes" else "No")
