package JaguarBank

fun main() {


    val jaguarBank = JaguarBank()
    var opcao: Int

    do {
        println("\n --- 😎 Bem vindos ao Jaguar Bank 😎 --- ")
        println("1. Criar conta")
        println("2. Listar contas")
        println("3. Acessar conta")
        println("0. Sair")

        print("Digite uma opcao: ")
        opcao = readln().toInt()

        when (opcao) {
            1 -> {
                print("Digite o nome do titular: ")
                val nome = readln()
                jaguarBank.criarConta(nome)
            }

            2 -> jaguarBank.mostrarContas()

            3 -> {
                print("Digite o numero da conta: ")
                val numero = readln().toInt()

                val conta = jaguarBank.pesquisarConta(numero)

                if (conta == null) {
                    println("Conta nao encontrada!")
                } else {
                    var opcaoConta: Int
                    do {
                        println("\n-- 😁 Bem vindo ${conta.titular} 😁 --")
                        println("Saldo: R$ ${conta.saldo}")
                        println("1 - Depositar")
                        println("2 - Sacar")
                        println("3 - Transferir")
                        println("4 - Listar Extratos")
                        println("5 - Listar Últimos 2 Extratos")
                        println("0 - Sair")

                        print("Digite uma opcao: ")
                        opcaoConta = readln().toInt()

                        when (opcaoConta) {
                            1 -> {
                                print("Digite o valor do depósito: ")
                                val valor = readln().toDouble()
                                conta.depositar(valor)
                            }
                            2 -> {
                                print("Digite o valor do saque: ")
                                val valor = readln().toDouble()
                                conta.sacar(valor)
                            }
                            3 -> {
                                print("Digite o valor da transferência: ")
                                val valor = readln().toDouble()
                                print("Digite o número da conta destino: ")
                                val numeroDestino = readln().toInt()

                                val contaDestino = jaguarBank.pesquisarConta(numeroDestino)
                                if (contaDestino != null) {
                                    conta.transferir(valor, contaDestino)
                                } else {
                                    println("Conta destino não encontrada.")
                                }
                            }
                            4 -> conta.listarExtratos()
                            5 -> conta.listarUltimosDoisExtratos()
                        }
                    } while (opcaoConta != 0)
                }
            }
        }

    } while (opcao != 0)

    println("Obrigado por usar o Jaguar Bank! 🐆💰")
}










