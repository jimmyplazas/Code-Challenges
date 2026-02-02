package dev.alejo.challenges

/*
 * Escribe una función que reciba dos palabras (String) y retorne
 * verdadero o falso (Bool) según sean o no anagramas.
 * - Un Anagrama consiste en formar una palabra reordenando TODAS
 *   las letras de otra palabra inicial.
 * - NO hace falta comprobar que ambas palabras existan.
 * - Dos palabras exactamente iguales no son anagrama.
 */

fun main() {
    println(areAnagrams("amor", "roma")) // true
    println(areAnagrams("listen", "silent")) // true
    println(areAnagrams("hola", "hola")) // false
    println(areAnagrams("casa", "casas")) // false
}

fun areAnagrams(firstWord: String, secondWord: String): Boolean {
    if(firstWord == secondWord || firstWord.length != secondWord.length) return false
    val sortedFirstWord = firstWord.toCharArray().sorted()
    val sortedSecondWord = secondWord.toCharArray().sorted()
    return sortedFirstWord == sortedSecondWord
}