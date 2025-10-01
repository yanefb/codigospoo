//package GodOfJaguar
//
//fun main() {
//
//    // Personagens
//    val kratos = Personagem("Kratos da Silva", 100)
//    val atreus = Personagem("Atreus da Silva", 100)
//    val thor = Personagem("Thor da Silva", 100, 50)
//
//    // Inimigos
//    val bixoGelo = Inimigo("Bixo Gelo da Sousa", "Gelo")
//    val pebaFogo = Inimigo("Peba", "Fogo")
//
//    // Chefões
//    val ares = Chefao("Ares da Fonseca")
//    val valkria = Chefao("Valkria de Jaguaruana", "Valkria")
//
//    // Poderes
//    println("Ares: ${ares.poder}")
//    println("Valkria: ${valkria.poder}")
//
//    // Cenário
//    val listaPersonagens = mutableListOf(kratos, atreus, thor)
//    val listaInimigos = mutableListOf(bixoGelo, pebaFogo)
//    val listaChefes = mutableListOf(ares, valkria)
//
//    val cenario = Cenario("JaguaVerna", listaPersonagens, listaInimigos, listaChefes)
//
//    // Listando personagens
//    cenario.listarPersonagens()
//
//    // Criando e adicionando novo personagem
//    val novoPersonagem = Personagem("Frejar Costa", 120, 3)
//    cenario.adicionarPersonagem(novoPersonagem)
//
//    // Listando novamente para verificar inclusão
//    cenario.listarPersonagens()
//
//    // Ataques de exemplo
//    kratos.atacar("Machado")
//    atreus.atacar("Arco e Flecha")
//}

