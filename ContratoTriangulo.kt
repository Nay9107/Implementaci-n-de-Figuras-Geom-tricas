package com.example.triangulo4a.Contratos

interface ContratoFiguras {

    interface Vista {
        fun mostrarResultado(mensaje: String)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularRectangulo(base: Double, altura: Double)
        fun calcularTriangulo(base: Double, altura: Double)
        fun calcularCirculo(radio: Double)
    }

    interface Modelo {
        fun areaRectangulo(base: Double, altura: Double): Double
        fun perimetroRectangulo(base: Double, altura: Double): Double

        fun areaTriangulo(base: Double, altura: Double): Double
        fun perimetroTriangulo(lado1: Double, lado2: Double, base: Double): Double

        fun areaCirculo(radio: Double): Double
        fun perimetroCirculo(radio: Double): Double
    }
}