package assignment

fun main() {
    val scores = studentScores()
    val bestScore = bestScore(scores)
    assignGrades(scores, bestScore)
}

fun studentScores(): MutableList<Int> {
    print("Enter Scores:")
    val length = readln().toInt()

    val scores = mutableListOf<Int>()
    for (i in 1..length) {
        val score = readln().toInt()
        scores.add(score)
    }
    return scores
}

fun bestScore(scores: MutableList<Int>): Int {
    var bestScore = scores[0]
    for (score in scores) if (score > bestScore) bestScore = score
    return bestScore
}

fun grade(score: Int, bestScore: Int): String {
    return if (score >= bestScore - 10) "A"
    else if (score >= bestScore - 20) "B"
    else if (score >= bestScore - 30) "C"
    else if (score >= bestScore - 40) "D"
    else "F"
}

fun assignGrades(scores: MutableList<Int>, bestScore: Int) {
    for (i in scores.indices) {
        val grade = grade(scores[i], bestScore)
        println("Student ${i + 1} score is ${scores[i]} and grade is $grade")
    }
}