package Collections

fun main() {
    val readOnlyShapes: List<String> = listOf("Triangle", "Square", "Circle")
    println(readOnlyShapes)
    println("The first item in the list is ${readOnlyShapes[0]}")
    println("The first item in the list is ${readOnlyShapes.first()}")
    println("The last item in the list is ${readOnlyShapes.last()}")
    println("The list has ${readOnlyShapes.count()} items")
    println("Circle" in readOnlyShapes)

    val shapes: MutableList<String> = mutableListOf("Triangle", "Square", "Circle")
    val shapesLocked: List<String> = shapes
    println(shapesLocked)
    shapes.add("Pentagon")
    println(shapes)
    shapes.remove("Pentagon")
    println(shapes)
}