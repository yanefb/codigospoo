package Revisao2

class AudioConfig {
    companion object  {
        var volumesMusic: Int=0
        var volumesEfeitos: Int=0
        fun aumentar() {

            if (volumesMusic <100){
                volumesMusic++
                println("Volume $volumesMusic")

            }else{
                println("Volume Máximo")
            }
        }

        fun diminuir() {
            if (volumesMusic>0){
                volumesMusic --
                println("Volume $volumesMusic")
            }else{
                println("Volume minimo")
            }

        }


    }

}