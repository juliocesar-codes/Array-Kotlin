package model

class Gerente: Funcionario() {
    override fun consultarSalario(){
        salario += (salario * 20)/100
        println(salario)
    }
}