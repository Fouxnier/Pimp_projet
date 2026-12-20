package Game

import Graphics._
import Grid._
import Input._

import java.awt.event.KeyEvent

object Game extends App {

  //Taille minimum de 8 pour 4 etudiant
  val newGrid: Grid = new Grid(8, 8)

  /*
  println(newGrid.showGridOnConsole())
  println(newGrid.showStudents())

   */

  val window: GameWindow = new GameWindow(200, 200)
  val inputManager: InputManager = new InputManager(window.getWindow())

  var gameOn: Boolean = true
  var gamePause: Boolean = false

  while(gameOn){

  }


  def keyPressed(key: KeyEvent): Unit = {

    key.getKeyCode match {
      case KeyEvent.VK_SPACE => println(s"Key ${key.getKeyChar} has been pressed")
      case KeyEvent.VK_A => println(s"Key ${key.getKeyChar} has been pressed")
      case KeyEvent.VK_S => println(s"Key ${key.getKeyChar} has been pressed")
      case KeyEvent.VK_D => println(s"Key ${key.getKeyChar} has been pressed")
      case KeyEvent.VK_W => println(s"Key ${key.getKeyChar} has been pressed")
      case _ =>
    }

  }



}


