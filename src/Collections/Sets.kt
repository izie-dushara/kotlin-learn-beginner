package Collections

fun main() {
    val readOnlyFruit: Set<String> = setOf("Apple", "Banana", "Cherry", "Cherry")
    println("This set has ${readOnlyFruit.count()} unique items")
    println("Banana" in readOnlyFruit)

    val fruit: MutableSet<String> = mutableSetOf("Apple", "Banana", "Cherry", "Cherry")
    val fruitLocked: Set<String> = fruit

    fruit.add("Dragonfruit")
    println(fruit)


    fruit.remove("Dragonfruit")
    println(fruit)
    println(readOnlyFruit)
}