//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {


    val piloto1 = Piloto("Thiago", 25, 7)
    val piloto2 = Piloto("Rodrigo", 30, 8)
    val piloto3 = Piloto("Lucas", 22, 9)
    val piloto4 = Piloto("Rhuan", 35, 5)


    val carro1 = Carro("Carro1", 200, 10, 8, 100, 5, 9, piloto1)
    val carro2 = Carro("Carro2", 190, 9, 9, 100, 6, 8, piloto2)
    val carro3 = Carro("Carro3", 210, 11, 7, 100, 7, 7, piloto3)
    val carro4 = Carro("Carro4", 180, 8, 10, 100, 5, 10, piloto4)


    val lista = listOf(carro1, carro2, carro3, carro4)


    val corrida = Pista("Interlagos", lista, 5, "Chuvoso")


    corrida.iniciarCorrida()


    corrida.mostrarPlacar()
}