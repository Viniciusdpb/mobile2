#!/usr/bin/env kotlin
fun main() {
    val numero = readln().toInt()
    if (numero % 2 == 0) {
        println("O número $numero é par")
    }
    else {
        println("O número é $numero é impar")
    }
}
