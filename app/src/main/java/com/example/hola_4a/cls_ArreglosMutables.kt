package com.example.hola_4a

class cls_ArreglosMutables {
    var Calificaciones=mutableListOf<Float>()

    fun Captura(){
        println("Captura tus calificaciones")
        for (i in 1..7){
            println("Captura la calificacion ${i}: ")
            val cal: Float=readln().toFloat()
            Calificaciones.add(cal)
        }
    }

    fun Imprimir(){
        println("Las Calificaciones capturadas son: ")
        for (i in 1..7){
            println("La calificacion ${i} es ${Calificaciones[i-1]}")
        }
    }
    fun calcularPromedio(){
        val suma = Calificaciones.sum()
        val promedio = suma / Calificaciones.size

        println("El promedio de las calificaciones es:  ${promedio}")
    }

    fun contarAprobadas() {
        var aprobadas = 0
        for (i in 0..6) {
            val cal = Calificaciones[i]
            if (cal >= 7) {
                aprobadas++
            }
        }
        println("El total de materias aprobadas: $aprobadas")
    }

    fun contarReprobadas(){
        var reprobadas = 0
        for (i in 0..6) {
            val cal = Calificaciones[i]
            if (cal < 7) {
                reprobadas++
            }
        }
        println("El total de materias reprobadas: $reprobadas")
    }
    fun obtenerCalificacionMaxima(){
        var maximaCalificacion = 0
        for (cal in Calificaciones) {
            if (cal > maximaCalificacion) {
                maximaCalificacion = cal.toInt()
            }
        }
        println("La calificacion mas alta es: $maximaCalificacion")
    }
    fun obtenerCalificacionMinima(){
        var minimaCalificacion = 10
        for (cal in Calificaciones){
            if (cal < minimaCalificacion){
                minimaCalificacion = cal.toInt()
            }
        }
        println("La calificacion mas baja es: $minimaCalificacion")
    }

}