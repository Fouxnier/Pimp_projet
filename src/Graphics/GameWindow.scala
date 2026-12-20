package Graphics

import hevs.graphics.FunGraphics

class GameWindow(heigth: Int, Length: Int) {

  val window: FunGraphics = new FunGraphics(heigth, Length)

  def getWindow(): FunGraphics = {
    return window
  }

}
