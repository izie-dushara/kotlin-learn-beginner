package BasicTypes

fun main() {
    var customers = 10

    customers = 8

    customers = customers + 3
    customers += 7
    customers -= 3
    customers *= 2
    customers /= 3

    println(customers)

    var test = 10
    test %= 3
    println(test)

    val score: UInt = 100u
    println(score)

    val currentTemp: Float = 24.5f
}
