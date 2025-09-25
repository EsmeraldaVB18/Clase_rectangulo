package com.example.nuevo.View

import com.example.nuevo.Contract.Triangulocontract
import com.example.nuevo.Presenter.cls_TrianguloPresenter
import com.example.nuevo.Presenter.cls_RectanguloPresenter
import java.util.InputMismatchException
import java.util.Scanner

class cls_FigurasView : Triangulocontract.TrianguloVista, Triangulocontract.RectanguloVista {
    private lateinit var triPresenter: cls_TrianguloPresenter
    private lateinit var rectPresenter: cls_RectanguloPresenter

    fun setPresenters(tri: cls_TrianguloPresenter, rect: cls_RectanguloPresenter) {
        triPresenter = tri
        rectPresenter = rect
    }

    fun inicio() {
        val sc = Scanner(System.`in`)
        mainLoop@ while (true) {
            println()
            println("=== Calculadora de Figuras ===")
            println("1) Triangulo")
            println("2) Rectangulo")
            println("0) Salir")
            print("Elige una opcion: ")

            val opcion = try { sc.nextInt() } catch (e: InputMismatchException) {
                sc.nextLine(); println("Entrada invalida"); continue@mainLoop
            }

            when (opcion) {
                1 -> menuTriangulo(sc)
                2 -> menuRectangulo(sc)
                0 -> {
                    println("Saliendo..."); break@mainLoop
                }
                else -> println("Opcion no valida")
            }
        }
    }

    private fun menuTriangulo(sc: Scanner) {
        println()
        println("--- Menu Triangulo ---")
        println("1) Calcular area")
        println("2) Calcular Perimetro ")
        println("3) Calcular Tipo")
        println("0) Volver")
        print("Elige una opcion: ")

        val op = try { sc.nextInt() } catch (e: InputMismatchException) {
            sc.nextLine(); println("Entrada invalida"); return
        }

        when (op) {
            1 -> {
                try {
                    print("Base: "); val base = sc.nextFloat()
                    print("Altura: "); val altura = sc.nextFloat()
                    triPresenter.calcularArea(base, altura)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }
            2 -> {
                try {
                    print("Lado 1: "); val l1 = sc.nextFloat()
                    print("Lado 2: "); val l2 = sc.nextFloat()
                    print("Lado 3: "); val l3 = sc.nextFloat()
                    triPresenter.calcularPerimetro(l1, l2, l3)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros.")
                }
            }
            3 -> {
                try {
                    print("Lado 1: "); val l1 = sc.nextFloat()
                    print("Lado 2: "); val l2 = sc.nextFloat()
                    print("Lado 3: "); val l3 = sc.nextFloat()
                    triPresenter.calcularTipo(l1, l2, l3)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }
            0 -> return
            else -> println("Opcion invalida")
        }
    }

    private fun menuRectangulo(sc: Scanner) {
        println()
        println("--- Rectangulo ---")
        println("1) Calcular area")
        println("2) Calcular Perimetro")
        println("3) Calcular Tipo ")
        println("4) Verificar ")
        println("0) Volver")
        print("Elige una opcion: ")

        val op = try { sc.nextInt() } catch (e: InputMismatchException) {
            sc.nextLine(); println("Entrada invalida"); return
        }

        when (op) {
            1 -> {
                try {
                    print("Base: "); val base = sc.nextFloat()
                    print("Altura: "); val altura = sc.nextFloat()
                    rectPresenter.calcularArea(base, altura)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }
            2 -> {
                try {
                    print("Base: "); val base = sc.nextFloat()
                    print("Altura: "); val altura = sc.nextFloat()
                    rectPresenter.calcularPerimetro(base, altura)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }
            3 -> {
                try {
                    print("Base: "); val base = sc.nextFloat()
                    print("Altura: "); val altura = sc.nextFloat()
                    rectPresenter.calcularTipo(base, altura)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }
            4 -> {
                try {
                    print("Base: "); val base = sc.nextFloat()
                    print("Altura: "); val altura = sc.nextFloat()
                    rectPresenter.verificarRectangulo(base, altura)
                } catch (e: InputMismatchException) {
                    sc.nextLine(); println("invalida, debes ingresar numeros")
                }
            }


        }
    }
    override fun mostrarResultadoTriangulo(resultado: String) {
        println("[Triangulo] $resultado")
    }

    override fun mostrarErrorTriangulo(error: String) {
        println("[Error Triangulo] $error")
    }

    override fun mostrarResultadoRectangulo(resultado: String) {
        println("[Rectangulo] $resultado")
    }

    override fun mostrarErrorRectangulo(error: String) {
        println("[Error Rectangulo] $error")
    }
}

