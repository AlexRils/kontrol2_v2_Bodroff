class Insectsheir(name: String, skor: Double, color: String, foot: String, living: String, rast: Double ): Insects() {


fun Speedkm(skor: Double){
    var skor2 = skor * 3.6
    println("скорость в час - ${skor2}")

}

fun TimePol(skor: Double, rast: Double) {
    var time = rast/skor
    println("время полета в час ${time}")

    }


    fun Insectsheir(_name: String, _Skor: Double, _Color: String, _foot: String, _living: String, _rast: Double) {
        name = _name
        skor = _Skor
        color = _Color
        foot = _foot
        living = _living
        rast = _rast
    }





}