package ControlFlow

fun main() {
    for (num in 1 ..100) {
        println(
            when {
                num % 15 == 0 -> "FizzBuzz"
                num % 3 == 0 -> "Fizz"
                num % 5 == 0 -> "Buzz"
                else -> "$num"
            }
        )
    }
}