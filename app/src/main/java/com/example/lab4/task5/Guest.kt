package com.example.lab4.task5

class Guest(name: String) : User(name) {
    override fun describe() {
        println("Гость: $name")
    }
}