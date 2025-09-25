package com.example.nuevo.Contract

interface Triangulocontract {

    interface TrianguloVista {
        fun mostrarResultadoTriangulo(resultado: String)
        fun mostrarErrorTriangulo(error: String)
    }

    interface RectanguloVista {
        fun mostrarResultadoRectangulo(resultado: String)
        fun mostrarErrorRectangulo(error: String)
    }

    interface TrianguloPresenter {
        fun calcularArea(base: Float, altura: Float)
        fun calcularPerimetro(lado1: Float, lado2: Float, lado3: Float)
        fun calcularTipo(lado1: Float, lado2: Float, lado3: Float)
    }

    interface RectanguloPresenter {
        fun calcularArea(base: Float, altura: Float)
        fun calcularPerimetro(base: Float, altura: Float)
        fun calcularTipo(base: Float, altura: Float)
        fun verificarRectangulo(base: Float, altura: Float)

    }

    // --- Models ---
    interface TrianguloModel {
        fun calcularArea(base: Float, altura: Float): Float
        fun calcularPerimetro(lado1: Float, lado2: Float, lado3: Float): Float
        fun calcularTipo(lado1: Float, lado2: Float, lado3: Float): String
    }

    interface RectanguloModel {
        fun CalcularAreaRectangulo(base: Float, altura: Float): Float
        fun CalcualrPerimetroRectangulo(base: Float, altura: Float): Float
        fun VerificarRectangulo(base: Float, altura: Float): Boolean
        fun CalcularTipoRectangulo(base: Float, altura: Float): String

    }
}


