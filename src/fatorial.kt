fun main(){
    var numero = 5
    var fatorial = listOf<Int>()

    for(i in numero downTo 1){
        fatorial = fatorial.plus(i)
    }
//    println(fatorial)
    var result = fatorial.reduce { sum, element -> sum * element }
    println(result)
}