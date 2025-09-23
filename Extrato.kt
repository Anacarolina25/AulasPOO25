package JaguarBank

import java.time.LocalDate

class Extrato(
    var descricao: String,
    var valor: Double
){
    var data: String = LocalDate.now().toString()



    fun listarUltimosExtratos(ultimoExtrato: List<Extrato>) {


    }
}