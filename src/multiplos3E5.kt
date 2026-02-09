fun main(){
    var i = 1
    while (i <= 100){
        if (i % 3 == 0 && i % 5 == 0){println("$i BatataQuente")}
        else if (i % 3 == 0){println("$i Batata")}
        else if (i % 5 == 0){println("$i Quente")}
        i++
    }
}