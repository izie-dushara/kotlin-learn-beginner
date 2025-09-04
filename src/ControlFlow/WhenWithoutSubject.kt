package ControlFlow

fun main() {
    val trafficLightState = "Red"

    val trafficAction = when {
        trafficLightState == "Green" -> "Go"
        trafficLightState == "Yellow" -> "Slow down"
        trafficLightState == "Red" -> "Stop"
        else -> "Malfunction"
    }

    println(trafficAction)

    val trafficActionSubject = when (trafficLightState) {
        "Green" -> "Go"
        "Yellow" -> "Slow Down"
        "Red" -> "Stop"
        else -> "Malfunction"
    }

    println(trafficActionSubject)
}