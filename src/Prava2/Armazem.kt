//package Prava2
//
//class Armazem (private val pecasDisponiveis = mutableListOf<Peca>) {
//
//    fun adicionar(p: Peca) {
//        pecasDisponiveis.add(p)
//        println("Peça adicionada ao armazém!")
//    }
//
//    fun remover(p: Peca) {
//        if (pecasDisponiveis.remove(p)) {
//            println("Peça removida do armazém!")
//        } else {
//            println("Peça não encontrada.")
//        }
//    }
//
//    fun listar() {
//        println("=== Peças no Armazém ===")
//        if (pecasDisponiveis.isEmpty()) {
//            println("Nenhuma peça disponível.")
//        } else {
//            for (p in pecasDisponiveis) {
//                p.listar()
//            }
//        }
//    }
//}