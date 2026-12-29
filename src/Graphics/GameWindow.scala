package Graphics

import Grid._
import hevs.graphics.FunGraphics

import java.awt.Color

class GameWindow(heigth: Int, Length: Int) {

  val window: FunGraphics = new FunGraphics(heigth, Length)

  def getWindow(): FunGraphics = {
    return window
  }

  def Init(grid: Grid): Unit = {

    val gridHeight: Int = grid.getSizeOfGrid()._1
    val gridLength: Int = grid.getSizeOfGrid()._2
    DrawGrid(gridHeight, gridLength, grid)

  }

  private def DrawGrid(gridHeight: Int, gridLength: Int, grid: Grid): Unit = {

    val heightPerCase: Int = window.getFrameHeight() / gridHeight
    val lengthPerCase: Int = window.getFrameWidth() / gridLength

    for(line: Int <- 0 until gridHeight){

      for(column: Int <- 0 until gridLength){


        println(s"line: $line, column: $column")

        val posX: Int = column * lengthPerCase
        val posY: Int = line * heightPerCase

        val midPosX: Int = posX + lengthPerCase/2
        val midPosY: Int = posY + heightPerCase/2

        val symbol: Char = grid.getCase(line, column).getSymbol()
        println(symbol)

        window.drawString(posX = midPosX, posY = midPosY, str = symbol.toString, color = Color.BLACK)

        window.drawRect(posX, posY, lengthPerCase, heightPerCase)


      }

    }



  }

}
