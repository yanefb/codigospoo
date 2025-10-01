package JaguarFit.Menu

import JaguarFit.JaguarFit
import JaguarFit.Instrutor
import JaguarFit.Treino

class MenuInstrutor {
    fun mostrarMenu(jaguarFit: JaguarFit){
        print("Digite o ID do instrutor: ")
        val id = readln().toInt()
        val instrutor = jaguarFit.buscarInstrutor(id)

        if (instrutor == null) {
            println("Instrutor não encontrado!")
            return
        }

        var opcao: Int
        do {
            println("\n=== Menu Instrutor ===")
            println("1 - Listar alunos")
            println("2 - Adicionar treino a um aluno")
            println("0 - Voltar")

            print("Escolha uma opção: ")
            opcao = readln().toInt()

            when(opcao){
                1 -> jaguarFit.listarAlunos()
                2 -> {
                    print("Digite o ID do aluno: ")
                    val idAluno = readln().toInt()
                    val aluno = jaguarFit.buscarAluno(idAluno)

                    if (aluno == null) {
                        println("Aluno não encontrado!")
                    } else {
                        print("Descrição do treino: ")
                        val desc = readln()
                        print("Duração em minutos: ")
                        val minutos = readln().toInt()

                        val treino = instrutor.criarTreino(desc, minutos)
                        instrutor.adicionarTreinoParaAluno(treino, aluno)
                        println("Treino adicionado com sucesso!")
                    }
                }
            }
        } while(opcao != 0)
    }
}