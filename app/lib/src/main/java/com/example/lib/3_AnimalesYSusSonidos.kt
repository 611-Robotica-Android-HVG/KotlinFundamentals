//Objetivo: Entender cómo una clase puede heredar propiedades
// y métodos de otra clase, y personalizar su comportamiento
package tareaPOO
open class Animal (val nombre: String, val edad: Int) {
    open fun hacerSonido () {
        println("Sonido generico")
    }
    fun describirse(){
        println("Soy $nombre y tengo $edad años")
    }
}

class Perro(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡Guau!")
    }
}

class Gato(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡Meow!")
    }
}

class Vaca(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("¡MUUuUUu!")
    }
}

fun main () {
    val perro = Perro("Rex", 3)
    perro.describirse()
    perro.hacerSonido()

    val vaca = Vaca("Charlie", 8)
    vaca.describirse()
    vaca.hacerSonido()

    val gatico = Gato("Pedro", 6)
    gatico.describirse()
    gatico.hacerSonido()
}
