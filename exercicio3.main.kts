#!/usr/bin/env kotlin
fun main (){
    val idade = readln().toInt()
    if (idade <= 12) {
        println("Criança")
    }else if (idade <= 17) {
        println("Adolescente")
    }else if (idade <= 59) {
        println("Adulto")
    }else {
        println("Idosos")
    }

}
