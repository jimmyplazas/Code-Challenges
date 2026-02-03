package dev.alejo.challenges

/*
 * Escribe un programa que imprima los 50 primeros números de la sucesión
 * de Fibonacci empezando en 0.
 * - La serie Fibonacci se compone por una sucesión de números en
 *   la que el siguiente siempre es la suma de los dos anteriores.
 *   0, 1, 1, 2, 3, 5, 8, 13...
 *
 * f(n) = f(n-1) + f(n-2)
 */

fun main() {
    getFibonacciSeriesOf(50).forEach(::println)
}

fun getFibonacciSeriesOf(number: Int): List<Long> {
    require(number > 0) { "Number must be positive" }

    val result = mutableListOf<Long>()

    var first = 0L
    var second = 1L

    repeat(number) {
        result.add(first)

        val next = first + second
        first = second
        second = next
    }

    return result
}

