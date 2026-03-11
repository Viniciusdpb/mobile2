#!/usr/bin/env kotlin
fun main() {
    val array = arrayOf(1,2,3,4)
    var soma = 0
    for (numero in array) {
        if (numero % 2 == 0) {
            soma += numero
            println("Os números $numero são pares")
            println("A soma dos numeros é $soma")
        }
    }
}
