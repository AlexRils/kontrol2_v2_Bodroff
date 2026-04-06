import kotlinx.coroutines.*

fun main() {

    try {

        var insec = arrayOfNulls<Insects>(3)

        println("введите n")
        var n: Int = readln().toInt()
        if (n>0) {
            GlobalScope.launch {
                for (i in insec.indices) {

                    println("введите название")
                    var name: String = readln()
                    println("введите скорость")
                    var skor: Double = readln().toDouble()
                    println("введите цвет")
                    var color: String = readln()
                    println("Введите место обитания")
                    var livin: String = readln()
                    println("введите пищу")
                    var eat: String= readln()
                    println("введите время полета")
                    var time: Double = readln().toDouble()

                    var insec2 = Insectsheir(name, skor, color, eat, livin,time)
                    insec2.Speedkm(skor)
                    insec2.TimePol(skor, time)


                   // insec[i] = Insectsheir(name, skor, color, eat, livin,time)
                  //  insec[i].Speedkm(skor)
                   // insec[i].TimePol(skor, time)


                }

            }
            runBlocking { delay(3000) }
        }
        else {
            println("n должен быть больше 0")
        }


    }
    catch (E:Exception) {
        println("неверный ввод")
    }




}