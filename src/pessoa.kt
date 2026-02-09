import model.Pessoa

fun main(){
    var pessoa = Pessoa()
    pessoa.nome = "Maria"
    pessoa.idade = 25
    pessoa.cidade = "São Paulo"

    pessoa.apresentar(pessoa.nome, pessoa.idade, pessoa.cidade)
}