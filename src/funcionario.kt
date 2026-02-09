import model.Funcionario
import model.Gerente

fun main(){
    var funcionario = Funcionario()
    var gerente = Gerente()

    gerente.salario = 200.00
    gerente.consultarSalario()
}