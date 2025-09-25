package com.example.nuevo.Model

import com.example.nuevo.Contract.Triangulocontract
import kotlin.math.sqrt

class Cls_RectanguloModel : Triangulocontract.RectanguloModel {
    override fun CalcularAreaRectangulo(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun CalcualrPerimetroRectangulo(base: Float, altura: Float): Float {
        return 2f * (base + altura)
    }

    override fun VerificarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0f && altura > 0f
    }

    override fun CalcularTipoRectangulo(base: Float, altura: Float): String {
        return if (base == altura) "Cuadrado" else "Rectángulo"
    }

}
