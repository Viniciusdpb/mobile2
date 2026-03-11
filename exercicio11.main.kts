#!/usr/bin/env kotlin
fun main () {
    println("digite uma temperatura com 'º'")
    val C = readln().toInt()
    val F = C * 1.8 + 32
    println(F)

}
