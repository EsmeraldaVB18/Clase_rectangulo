package com.example.nuevo.Presenter

import com.example.nuevo.Contract.Triangulocontract
import com.example.nuevo.Model.Cls_RectanguloModel

class cls_RectanguloPresenter(
    private val vista: Triangulocontract.RectanguloVista
) : Triangulocontract.RectanguloPresenter {

    private val modelo: Triangulocontract.RectanguloModel = Cls_RectanguloModel()

    override fun calcularArea(base: Float, altura: Float) {
        if (modelo.VerificarRectangulo(base, altura)) {
            val area = modelo.CalcularAreaRectangulo(base, altura)
            vista.mostrarResultadoRectangulo("Area = $area")
        } else {
            vista.mostrarErrorRectangulo("Base o altura invalidas")
        }
    }

    override fun calcularPerimetro(base: Float, altura: Float) {
        if (modelo.VerificarRectangulo(base, altura)) {
            val perimetro = modelo.CalcualrPerimetroRectangulo(base, altura)
            vista.mostrarResultadoRectangulo("Perimetro = $perimetro")
        } else {
            vista.mostrarErrorRectangulo("Base o altura invalidas")
        }
    }

    override fun calcularTipo(base: Float, altura: Float) {
        if (modelo.VerificarRectangulo(base, altura)) {
            val tipo = modelo.CalcularTipoRectangulo(base, altura)
            vista.mostrarResultadoRectangulo("Tipo: $tipo")
        } else {
            vista.mostrarErrorRectangulo("Base o altura inválidas")
        }
    }

    override fun verificarRectangulo(base: Float, altura: Float) {
        if (modelo.VerificarRectangulo(base, altura)) {
            vista.mostrarResultadoRectangulo("Rectangulo valido")
        } else {
            vista.mostrarErrorRectangulo("Rectangulo invalido")
        }
    }


}
