package com.example.lab4.task3

class ImageButton : Clickable, Focusable {
    override fun click() {
        println("Кнопка нажата")
    }

    override fun focus() {
        println("Кнопка в фокусе")
    }
}