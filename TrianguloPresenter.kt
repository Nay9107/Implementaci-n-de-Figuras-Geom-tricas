package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Modelo.ModeloFiguras

/**
 * PresentadorFiguras
 *
 * El Presentador actúa como intermediario entre la Vista (UI) y el Modelo (lógica de negocio).
 * Recibe los datos desde la Vista, los valida, llama al Modelo para realizar los cálculos,
 * y finalmente devuelve los resultados a la Vista para mostrarlos.
 *
 * Este Presentador trabaja con tres figuras:
 *  - Triángulo
 *  - Rectángulo
 *  - Círculo
 */

interface VistaFiguras {
    fun mostrarResultado(resultado: String)
    fun mostrarError(msg: String)
}

class PresentadorFiguras(private val vista: VistaFiguras) {

    private val modelo = ModeloFiguras()

    // ------------------ TRIÁNGULO ------------------

    fun calcularAreaTriangulo(l1: Float, l2: Float, l3: Float) {
        if (l1 <= 0 || l2 <= 0 || l3 <= 0) {
            vista.mostrarError("Los lados deben ser mayores que cero")
            return
        }
        if (!modelo.validaTriangulo(l1, l2, l3)) {
            vista.mostrarError("Los lados no forman un triángulo válido")
            return
        }

        val area = modelo.areaTriangulo(l1, l2, l3)
        vista.mostrarResultado("Área del triángulo: $area")
    }

    fun calcularPerimetroTriangulo(l1: Float, l2: Float, l3: Float) {
        if (!modelo.validaTriangulo(l1, l2, l3)) {
            vista.mostrarError("Triángulo inválido")
            return
        }

        val perimetro = modelo.perimetroTriangulo(l1, l2, l3)
        vista.mostrarResultado("Perímetro del triángulo: $perimetro")
    }

    fun calcularTipoTriangulo(l1: Float, l2: Float, l3: Float) {
        if (!modelo.validaTriangulo(l1, l2, l3)) {
            vista.mostrarError("Triángulo inválido")
            return
        }

        val tipo = modelo.tipoTriangulo(l1, l2, l3)
        vista.mostrarResultado("Tipo: $tipo")
    }

    // ------------------ RECTÁNGULO ------------------

    fun calcularAreaRectangulo(base: Float, altura: Float) {
        if (base <= 0 || altura <= 0) {
            vista.mostrarError("Base y altura deben ser mayores que cero")
            return
        }

        val area = modelo.areaRectangulo(base, altura)
        vista.mostrarResultado("Área del rectángulo: $area")
    }

    fun calcularPerimetroRectangulo(base: Float, altura: Float) {
        if (base <= 0 || altura <= 0) {
            vista.mostrarError("Base y altura deben ser válidas")
            return
        }

        val perimetro = modelo.perimetroRectangulo(base, altura)
        vista.mostrarResultado("Perímetro del rectángulo: $perimetro")
    }

    // ------------------ CÍRCULO ------------------

    fun calcularAreaCirculo(radio: Float) {
        if (radio <= 0) {
            vista.mostrarError("El radio debe ser mayor que cero")
            return
        }

        val area = modelo.areaCirculo(radio)
        vista.mostrarResultado("Área del círculo: $area")
    }

    fun calcularPerimetroCirculo(radio: Float) {
        if (radio <= 0) {
            vista.mostrarError("El radio debe ser mayor que cero")
            return
        }

        val perimetro = modelo.perimetroCirculo(radio)
        vista.mostrarResultado("Perímetro del círculo: $perimetro")
    }
}
