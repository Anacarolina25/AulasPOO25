import JaguarBank.Conta
import JaguarBank.Extrato
import JaguarBank.JaguarBank


fun main() {

    var jaguarBank = JaguarBank()
    var opcao: Int

    do {
        println("Bem vindos ao jaguar Bank")
        println("1. Criar conta")
        println("2. Listar contas")
        println("3. Acessar conta")
        println("0. Sair")

        println("Digite uma opção:")
        opcao = readln().toInt()

        when (opcao) {
            1 -> {
                println("Digite o nome do titular:")
                val nome = readln()
                jaguarBank.criarConta(nome)
            }

            2 -> {
                jaguarBank.mostrarContas()
            }

            3 -> {
                println("Digite o número da conta:")
                var numero = readln().toInt()

                val conta = jaguarBank.pesquiarConta(numero)
                if (conta == null) {
                    println("Conta não encontrada!")
                } else {
                    //SubMenu da opção de conta
                    var opcaoConta: Int
                    do {
                        println("--Bem-vindo(a) ${conta.titular}--")
                        println("1. Mostrar saldo")
                        println("2. transferir")
                        println("3. lista extratos")
                        println("4. listar últimos extratos")
                        println("0. Sair")

                        print("Digite uma opcao:")
                        opcaoConta = readln().toInt()

                        when (opcaoConta) {
                            1 -> {
                                println("Saldo: ${conta.saldo}")
                            }

                            2 -> {
                                println("Digite o valor transferido:")
                                val valor = readln().toDouble()
                                println("Digite o numero da conta destino:")
                                val numDestino = readln().toInt()

                                val contaDestino = jaguarBank.pesquiarConta(numDestino)
                                if (contaDestino != null)
                                    conta.transferir(valor, contaDestino)
                            }
                            3->{
                              println(conta.listarExtrato(mutableListOf()))

                            }
                            4-> {
                               conta.listarUltimosExtratos(mutableListOf())
                            }
                        }
                    } while (opcaoConta != 0)

                }
            }
        }


    } while (opcao != 0)






//    jaguarBank.criarConta("Ana Carolina")
//    jaguarBank.criarConta("Carolina carvalho")
//
//    jaguarBank.mostrarContas()
//
//    var contaBuscada =  jaguarBank.pesquiarConta(103)
//
//    if (contaBuscada != null)
//        println("Opa, achei, conta ${contaBuscada.titular}")
//    else
//        println("Conta não encontrada!")

//
//    var carolina = Conta(12,"Ana Carolina",123)
//    var ana = Conta(12,"Ana carvalho",123)
//    carolina.mostarDados()
//    carolina.mostarDados()
//    carolina.depositar(700.0)
//    carolina.mostarDados()
//
//
//
//    carolina.sacar(200.0)
//    carolina.sacar(600.0)
//
//    carolina.mostarDados()
//
//    carolina.transferir(100.0,ana)
//
//    carolina.mostarDados()
//    ana.mostarDados()


}