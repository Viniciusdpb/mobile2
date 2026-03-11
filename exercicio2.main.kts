#!/usr/bin/env kotlin
fun main() {
    val numero = readln().toInt()
    if (numero > 0 ) {
        println("O número $numero é positivo")
    }else if(numero < 0) {
        println("O numero $numero é negativo")
    }else {
        println("O número $numero é zero")
    }
}
