package Collections

fun main() {
    val readOnlyJuiceMenu: Map<String, Int> = mapOf("apple" to 100, "kiwi" to 190, "orange" to 100)
    println(readOnlyJuiceMenu)
    println("The value of apple juice is: ${readOnlyJuiceMenu["apple"]}")
    println("The value of pineapple juice is: ${readOnlyJuiceMenu["pineapple"]}")
    println("This map has ${readOnlyJuiceMenu.count()} key-value pairs")
    println(readOnlyJuiceMenu.containsKey("kiwi"))

    println(readOnlyJuiceMenu.keys)
    println(readOnlyJuiceMenu.values)


    println("apple" in readOnlyJuiceMenu.keys)
    println("apple" in readOnlyJuiceMenu)
    println(200 in readOnlyJuiceMenu.values)
    val juiceMenu: MutableMap<String, Int> = mutableMapOf("apple" to 100, "kiwi" to 190, "orange" to 100)
    val juiceMenuLocked: Map<String, Int> = juiceMenu

    juiceMenu["coconut"] = 150
    println(juiceMenu)

    juiceMenu.put("pineapple", 200)
    println(juiceMenu)

    juiceMenu.remove("coconut")
    println(juiceMenu)


}