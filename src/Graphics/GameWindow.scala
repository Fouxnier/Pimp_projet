package Graphics

import hevs.graphics.FunGraphics

class GameWindow(heigth: Int, Length: Int) {

  val window: FunGraphics = new FunGraphics(heigth, Length)

  def getWindow(): FunGraphics = {
    return window
  }

  def Init(gridHeight: Int, gridLength: Int): Unit = {

    DrawGrid(gridHeight, gridLength)

  }

  private def DrawGrid(gridHeight: Int, gridLength: Int): Unit = {

    val heightPerCase: Int = window.getFrameHeight() / gridHeight
    val lengthPerCase: Int = window.getFrameWidth() / gridLength

    for(line: Int <- 0 until gridHeight){

      for(column: Int <- 0 until gridLength){

        val posX: Int = column * lengthPerCase
        val posY: Int = line * heightPerCase

        window.drawRect(posX, posY, lengthPerCase, heightPerCase)


      }

    }



  }

}
