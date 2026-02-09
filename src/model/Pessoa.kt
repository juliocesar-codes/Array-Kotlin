package model

class Pessoa {
    var nome: String = ""
    var idade: Int = 0
    var cidade: String = ""

    fun apresentar(nome: String, idade: Int, cidade: String) {
        println("$nome tem  $idade anos e mora em $cidade")
    }

}