fun main(){
    var itens = listOf<Double>(100.00,610.00,123.00,561.99,1.00)
    var total = itens.reduce { sum, element -> sum + element }
    println(total)
}