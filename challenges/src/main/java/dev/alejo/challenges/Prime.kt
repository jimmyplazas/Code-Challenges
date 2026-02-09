package dev.alejo.challenges

import kotlin.math.sqrt

/*
 * Escribe un programa que se encargue de comprobar si un número es o no primo.
 * Hecho esto, imprime los números primos entre 1 y 100.
 */

fun main() {
    (1..100)
        .filter(::isPrime)
        .forEach(::println)
}

private fun isPrime(number: Int): Boolean {
    if (number <= 1) return false
    if (number == 2) return true

    val limit = sqrt(number.toDouble()).toInt()

    for (i in 2..limit) {
        if (number % i == 0) return false
    }

    return true
}