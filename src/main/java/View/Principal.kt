package com.example.nuevo

import com.example.nuevo.View.cls_FigurasView
import com.example.nuevo.Presenter.cls_TrianguloPresenter
import com.example.nuevo.Presenter.cls_RectanguloPresenter

fun main() {
    val view = cls_FigurasView()
    val triPresenter = cls_TrianguloPresenter(view)
    val rectPresenter = cls_RectanguloPresenter(view)
    view.setPresenters(triPresenter, rectPresenter)
    view.inicio()
}
