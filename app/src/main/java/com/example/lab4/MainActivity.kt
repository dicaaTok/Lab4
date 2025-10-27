package com.example.lab4

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lab4.task1.Music
import com.example.lab4.task1.Playable
import com.example.lab4.task1.Video
import com.example.lab4.task2.Microwave
import com.example.lab4.task2.WashingMachine
import com.example.lab4.task3.ImageButton
import com.example.lab4.task4.Bicycle
import com.example.lab4.task4.Car
import com.example.lab4.task5.Admin
import com.example.lab4.task5.Guest
import com.example.lab4.task5.checkAccess

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val music: Playable = Music()
        val video: Playable = Video()

        music.play()
        video.play()

        Toast.makeText(this, "Играет музыка", Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "Воспроизводится видео", Toast.LENGTH_SHORT).show()
    }
}

fun main() {
    val music: Playable = Music()
    val video: Playable = Video()

    music.play()
    video.play()
}
fun main2() {
    val washer = WashingMachine("Samsung")
    val microwave = Microwave("LG")

    washer.turnOn()
    microwave.turnOff()
}
fun main3() {
    val button = ImageButton()
    button.focus()
    button.click()
}
fun main4() {
    val car = Car("Toyota")
    val bike = Bicycle("Giant")

    car.fuelUp()
    car.move(50)

    bike.fuelUp()
    bike.move(10)
}
fun main5() {
    val admin = Admin("Айбек")
    val guest = Guest("Бекзат")

    admin.describe()
    checkAccess(admin)

    guest.describe()
    checkAccess(guest)
}




