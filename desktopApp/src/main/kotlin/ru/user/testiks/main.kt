package ru.user.testiks

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlin.random.Random

fun V(){
    println("One day")
}

fun D(){
    println("we did that")
}
fun B(){
    val guess = readlnOrNull()?.toIntOrNull()
    println(guess)
}
fun main(){

     V()
     D()

}
