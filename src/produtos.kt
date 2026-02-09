fun main(){
    var produtos = mapOf(

        "Arroz" to 15.99,
        "Feijão" to 10.99,
        "Batata" to 5.99,
        "Picanha" to 100.99,
        "Kinder Ovo" to 1500.99
    )
    var num: Double = 0.00
    var maiorPreco = 0.00
    var nomePrecoMaior = ""
    for (preco in produtos){
        if (num <= preco.value){
            num = preco.value
            maiorPreco = preco.value
            nomePrecoMaior = preco.key
        }
    }
    println("O produto mais caro é ${maiorPreco} e é o ${nomePrecoMaior}")

}
