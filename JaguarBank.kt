package JaguarBank

class JaguarBank {
    val contas: MutableList<Conta>
    val agencia = 123
    var numero = 100


    //inicializar os atributos
    //construtor secundario

    constructor() {
        contas = mutableListOf()

    }

    fun criarConta(titular: String) {
        val contaNova: Conta
        if (numero == 100)
            contaNova = Conta(agencia, titular, numero, 100.0)
        else
            contaNova = Conta(agencia, titular, numero)
        contas.add(contaNova)
        numero++
        println("Conta criada com sucesso!")

    }

    fun mostrarContas() {
        println("----Contas do jaguar Bank----")
        for (Conta: Conta in contas) {
            Conta.mostarDados()

        }
    }

    fun pesquiarConta(numero: Int): Conta? {
        var contaBuscar: Conta? = null

        for (conta: Conta in contas) {
            if (numero == conta.numero)
            {
                contaBuscar = conta
                break
            }
        }
        return contaBuscar

    }

}
