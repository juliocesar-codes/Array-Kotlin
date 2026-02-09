import model.ContaBancaria

fun main(){
    var contaBancaria = ContaBancaria("Julio Cesar")
    contaBancaria.depositar(200.00)

    contaBancaria.sacar(100.00)

    contaBancaria.consultarSaldo()
}