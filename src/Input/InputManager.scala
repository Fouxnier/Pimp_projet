package Input

import hevs.graphics.FunGraphics

import java.awt.event.{KeyEvent, KeyListener}

import Game.Game


class InputManager(window: FunGraphics) {

  val currentWindow: FunGraphics = window

  val nbrOfInput: Int = 5
  val inputKeys: Array[Int] = new Array(nbrOfInput)

  //+ Gerer le visuel des inputs ??


  init()


  private def init(): Unit = {

    inputKeys(0) = KeyEvent.VK_SPACE
    inputKeys(1) = KeyEvent.VK_W
    inputKeys(2) = KeyEvent.VK_S
    inputKeys(3) = KeyEvent.VK_A
    inputKeys(4) = KeyEvent.VK_D

  }

  val keyListener: KeyListener = new KeyListener {
    override def keyTyped(e: KeyEvent): Unit = {}

    override def keyPressed(e: KeyEvent): Unit = checkInputPressed(e)

    override def keyReleased(e: KeyEvent): Unit = {}
  }

  currentWindow.setKeyManager(keyListener)


  private def checkInputPressed(input: KeyEvent): Unit = {

    for(key: Int <- inputKeys){

      if(key == input.getKeyCode){

        Game.keyPressed(input)

      }

    }

  }



}
