abstract class Insects: InterfaceInsects {

   var name: String =""
   var skor: Double = 0.0
   var color: String=""
   var foot: String =""
   var living: String =""
    var rast: Double =0.0


    override fun Info() {
        println("${name} ${skor} ${color} ${foot} ${living}")
    }






}