package JaguarFit

import JaguarFit.Menu.MenuPrincipal

fun main() {
    println("-- Bem vindo ao JaguarFit --")

    val plano1 = Plano("Básico", 50.00, 3)
    val plano2 = Plano("Vip", 75.00, 5)
    val plano3 = Plano("Premium", 95.00, 7)

    plano1.mostrarPlano()

    val marcelo = Aluno(1, "Marcelo da Silva", plano1)
    val alcindo = Aluno(2, "Alcindo da Silva", plano2)
    val joao = Aluno(3, "João da Silva", plano3)

    marcelo.mostrarDados()

    val genivaldo = Instrutor(111, "Genivaldo Neto")


    val treinoPernas = genivaldo.criarTreino("Leg Press", 5)
    val treinoCostas = genivaldo.criarTreino("Remada baixa", 6)
    val treinoPeito = genivaldo.criarTreino("Cross over", 5)


    genivaldo.adicionarTreinoParaAluno(treinoPernas, marcelo)
    genivaldo.adicionarTreinoParaAluno(treinoPeito, marcelo)
    genivaldo.adicionarTreinoParaAluno(treinoPeito, alcindo)
    genivaldo.adicionarTreinoParaAluno(treinoCostas, joao)


    marcelo.mostrarTreinos()
    alcindo.mostrarTreinos()
    joao.mostrarTreinos()

    val jaguarFit = JaguarFit()
    jaguarFit.adicionarAluno(joao)
    jaguarFit.adicionarAluno(marcelo)
    jaguarFit.adicionarAluno(alcindo)
    jaguarFit.adicionarInstrutor(genivaldo)

    jaguarFit.listarAlunos()

    val menu = MenuPrincipal()
    menu.mostrarMenu(jaguarFit)
}







