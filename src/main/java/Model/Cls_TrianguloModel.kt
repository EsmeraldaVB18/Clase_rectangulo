package com.example.nuevo.Model

import com.example.nuevo.Contract.Triangulocontract
import kotlin.math.sqrt

class Cls_TrianguloModel : Triangulocontract.TrianguloModel {
    override fun calcularArea(base: Float, altura: Float): Float {
        return (base * altura) / 2f
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float, lado3: Float): Float {
        return lado1 + lado2 + lado3
    }

    override fun calcularTipo(lado1: Float, lado2: Float, lado3: Float): String {
        return when {
            lado1 == lado2 && lado2 == lado3 -> "Equilátero"
            lado1 == lado2 || lado1 == lado3 || lado2 == lado3 -> "Isósceles"
            else -> "Escaleno"
        }
    }
}
