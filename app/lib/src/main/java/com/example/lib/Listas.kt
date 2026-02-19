package com.example.lib

fun main(){
        val numeros = listOf(11,32,13,4,52,61,7,318,29,210)
        val numerosQueCambian = mutableListOf<Int>()
        numerosQueCambian.add(2)
        numerosQueCambian.add(3)
        var numeroMaximo = numeros[0]
        //println(unNumero)
        for(n in numeros) {
           if (n > numeroMaximo) {
                   numeroMaximo = n
           }
        }
        println(numeroMaximo)
        val palindromo = "anita lava la tina"
        for(letra in palindromo) {
                println(letra)
        }

}
