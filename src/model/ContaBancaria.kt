package model

class ContaBancaria(var nomeTitular: String = "") {

    private var saldo: Double = 0.0

    fun depositar(deposito: Double) {
        saldo = saldo + deposito
        println("${nomeTitular} Foi depositado: $deposito na sua conta")
    }

    fun sacar(saque: Double) {
        saldo = saldo - saque
        println("${nomeTitular} Foi sacado: $saldo da sua conta")
    }

    fun consultarSaldo(): Double {
        println("${nomeTitular} Seu saldo é de: ${saldo}")
        return saldo
    }
}

