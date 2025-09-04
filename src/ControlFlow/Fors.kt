package ControlFlow

fun main() {
    for (num in 1..5) {
        print(num)
    }
    println();
    val cakes = listOf("carrot", "cheese", "chocolate")

    for (cake in cakes) {
        println("Yummy, it's a $cake cake!")
    }
}