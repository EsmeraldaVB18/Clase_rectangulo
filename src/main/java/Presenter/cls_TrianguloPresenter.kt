package com.example.nuevo.Presenter

import com.example.nuevo.Contract.Triangulocontract
import com.example.nuevo.Model.Cls_TrianguloModel

class cls_TrianguloPresenter(
    private val vista: Triangulocontract.TrianguloVista
) : Triangulocontract.TrianguloPresenter {

    private val modelo: Triangulocontract.TrianguloModel = Cls_TrianguloModel()

    override fun calcularArea(base: Float, altura: Float) {
        if (base > 0f && altura > 0f) {
            val area = modelo.calcularArea(base, altura)
            vista.mostrarResultadoTriangulo("Area = $area")
        } else {
            vista.mostrarErrorTriangulo("Base o altura invalidas")
        }
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float, lado3: Float) {
        if (lado1 > 0f && lado2 > 0f && lado3 > 0f) {
            val perimetro = modelo.calcularPerimetro(lado1, lado2, lado3)
            vista.mostrarResultadoTriangulo("Perimetro = $perimetro")
        } else {
            vista.mostrarErrorTriangulo("Lados invalidos")
        }
    }

    override fun calcularTipo(lado1: Float, lado2: Float, lado3: Float) {
        if (lado1 > 0f && lado2 > 0f && lado3 > 0f) {
            val tipo = modelo.calcularTipo(lado1, lado2, lado3)
            vista.mostrarResultadoTriangulo("Tipo: $tipo")
        } else {
            vista.mostrarErrorTriangulo("Lados invalidos")
        }
    }
}
