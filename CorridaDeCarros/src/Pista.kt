import kotlin.random.Random


class Pista(

    val nomePista: String,
    val competidores: List<Carro>,
    val voltas: Int,
    val clima: String

) {

    fun iniciarCorrida() {
        println("A corrida está iniciando na Pista $nomePista")
        println("Hoje, no dia da corrida, o clima está de $clima")
        println("Nossa corrida terá a quantidade de voltas de : $voltas\n")


        for (carro in competidores) {


            val sorte = Random.nextInt(1, 11)


            if (sorte > carro.resistencia) {
                carro.quebrou = true
                carro.distanciaPercorrida = 0
                println("A ${carro.modelo} quebrou e e está desclassificada")
            } else {

                var desempenho = carro.velocidade +
                        carro.aceleracao +
                        carro.freio +
                        (carro.piloto.habilidade * 10)


                if (clima == "Chuvoso") {
                    desempenho -= 15
                }


                val consumoTotal = carro.consumo * voltas
                desempenho -= consumoTotal


                desempenho += sorte

                carro.distanciaPercorrida = desempenho

                println("A ${carro.modelo} terminou a corrida!")
            }
        }
    }

    fun mostrarPlacar() {


        val ranking = competidores.sortedByDescending { it.distanciaPercorrida }

        println("\nO placar final ficou assim:")


        ranking.forEachIndexed { index, carro ->


            val status = if (carro.quebrou)
                "O carro quebrou ️"
            else
                "${carro.distanciaPercorrida} pontos"



            println("${index + 1}º - ${carro.modelo} (${carro.piloto.nome}) -> $status")
        }
    }
}