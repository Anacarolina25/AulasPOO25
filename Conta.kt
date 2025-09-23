package JaguarBank


class Conta(
    var agencia: Int,
    var titular: String,
    var numero: Int,
    var saldo: Double = 0.0,

    ) {

    val extratos = mutableListOf<Extrato>()

    fun mostarDados() {
        println("--------------")
        println("Numero:$numero")
        println("Titular:$titular")
        println("Saldo:$saldo")
        println("--------------")
    }

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            extratos.add(Extrato("Depósito", valor))
            println("Depositado R$ $valor com sucesso!")
        } else {
            println("Valor inválido")
        }

    }

    fun sacar(valor: Double) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            extratos.add(Extrato("Saque:", valor))
            println("Saque de R$ $saldo com sucesso!")
        } else {
            println("Saldo insuficiente ou valor inválido.")
        }
    }

    fun transferir(valor: Double, contaDestino: Conta) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            contaDestino.saldo+=valor
            extratos.add(Extrato("Transferir", valor))
            contaDestino.depositar(valor)
            extratos.add(Extrato("Tranferencia para: ${contaDestino.titular}",-valor))
            extratos.add(Extrato("Tranferencia de: ${this.titular}",valor))
            println("Jix de R$ $valor enviado para ${contaDestino.titular}")

        } else {
            println("Saldo insuficiente ou valor inválido.")
        }

    }
    fun listarExtrato(listaExtrato: MutableList<Extrato>) {
        println("---Lista de extratos:---")
        if (listaExtrato.isEmpty()) {
            println("Nenhum extrato disponível.")
            return
        }
        for (extrato in listaExtrato) {
            println("${extrato.data} - ${extrato.descricao} - ${extrato.valor}")

        }

    }
    fun listarUltimosExtratos(ultimoExtrato: List<Extrato>) {


    }
}

