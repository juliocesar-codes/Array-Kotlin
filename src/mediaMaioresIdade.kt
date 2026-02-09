fun main(){
    var idades = listOf<Int>(15,18,22,17,23,19,25)
    var maioresIdade = idades.filter { idade -> idade >= 18 }
    println(maioresIdade)
    var somaMaiores = maioresIdade.reduce { sum, element -> sum + element }
    var media = somaMaiores / maioresIdade.size
    println(media)
}