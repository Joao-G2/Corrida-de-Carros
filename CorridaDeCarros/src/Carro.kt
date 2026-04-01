class Carro(

    val modelo: String,
    val velocidade: Int,
    val aceleracao: Int,
    val freio: Int,
    val tanque: Int,
    val consumo: Int,
    val resistencia: Int,

    val piloto: Piloto

) {


    var distanciaPercorrida: Int = 0


    var quebrou: Boolean = false
}