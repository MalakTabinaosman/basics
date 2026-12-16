package assignment

fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    val average = getAverage(scores)
    analyzeScores(scores, average)
}

fun getAverage(scores: IntArray): Double {
    var sum = 0.0
    for (score in scores) sum += score
    return sum / scores.size
}

fun analyzeScores(scores: IntArray, average: Double) {
    var aboveAverage = 0
    var belowAverage = 0
    var equalAverage = 0
    for (score in scores) {
        when {
            score > average -> aboveAverage++
            score < average -> belowAverage++
            else -> equalAverage++
        }
    }

    println("Above average: $aboveAverage")
    println("Below average: $belowAverage")
    println("Equal average: $equalAverage")
}