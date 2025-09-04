package NullSafety

fun main() {
    val nullString: String? = null
    println(nullString?.length ?: 0)
}