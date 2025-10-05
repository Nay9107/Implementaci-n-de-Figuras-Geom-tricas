package com.example.triangulo4a.Modelo

import kotlin.math.PI
import kotlin.math.sqrt

class ModeloFiguras {

    // ------------------ TRIÁNGULO ------------------

    /
    fun areaTriangulo(l1: Float, l2: Float, l3: Float): Float {
        val s = (l1 + l2 + l3) / 2
        return sqrt(s * (s - l1) * (s - l2) * (s - l3))
    }

    /**
     * Calcula el perímetro de un triángulo.
     */
    fun perimetroTriangulo(l1: Float, l2: Float, l3: Float): Float {
        return l1 + l2 + l3
    }


    fun tipoTriangulo(l1: Float, l2: Float, l3: Float): String {
        return when {
            l1 == l2 && l2 == l3 -> "Triángulo equilátero"
            l1 != l2 && l2 != l3 && l1 != l3 -> "Triángulo escaleno"
            else -> "Triángulo isósceles"
        }
    }


    fun validaTriangulo(l1: Float, l2: Float, l3: Float): Boolean {
        return (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1)
    }

    // ------------------ RECTÁNGULO ------------------


    fun areaRectangulo(base: Float, altura: Float): Float {
        return base * altura
    }


    fun perimetroRectangulo(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    // ------------------ CÍRCULO ------------------


    fun areaCirculo(radio: Float): Float {
        return PI.toFloat() * radio * radio
    }

    fun perimetroCirculo(radio: Float): Float {
        return 2 * PI.toFloat() * radio
    }
}
