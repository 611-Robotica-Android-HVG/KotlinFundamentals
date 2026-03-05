//Objetivo: Usar polimorfismo para tratar objetos de diferentes clases
//de manera uniforme a trav´´es de una lista

package tareaPOO
abstract class Vehiculo(val marca: String, val velocidadMax: Int) {
    abstract fun tipoVehiculo(): String

    fun mostrarInfo() {
        println("${tipoVehiculo()}: $marca -Vel.max: $velocidadMax kn/h")
    }
}

class Auto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Auto"
}

class Moto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Moto"
}

class Camion(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Camion"
}

fun main() {
    val vehiculos: List<Vehiculo> = listOf(
        Auto("Toyota", 180),
        Moto("Honda", 220),
        Camion("Volvo", 120)
    )
    for (n in vehiculos) {
        n.mostrarInfo()
    }
}

