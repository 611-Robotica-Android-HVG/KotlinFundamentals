//Objetivo: Modelar una cuenta bancaria con saldo y operaciones básicas
package tareaPOO
class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0
    var saldoNuevo : Double = 0.0

    fun depositar(cantidad: Double) {
        saldoNuevo = cantidad + saldo
        println("Deposito Exitoso")
    }
    fun retirar(cantidad: Double) {
        if (saldoNuevo < 0.0 || saldoNuevo < cantidad) {
            println("ERROR: SALDO INSUFICIENTE")
        } else {
            saldoNuevo = saldoNuevo - cantidad
            println("Retiro Exitoso")
        }

    }
    fun mostrarSaldo() {
        println("Movimiento Bancario exitoso. SALDO: $saldoNuevo")
    }
}

fun main() {
    val cuenta = CuentaBancaria("Maria García")
    cuenta.depositar(1000.0)
    cuenta.retirar(1000.0)
    cuenta.mostrarSaldo()
}