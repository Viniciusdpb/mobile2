#!/usr/bin/env kotlin
fun main () {
    val numero = readln().toInt()
    for (numero2 in 1..10) {
        println("$numero X $numero2 = ${numero * numero2}")
    }
}
