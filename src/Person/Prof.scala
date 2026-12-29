package Person

class Prof(x: Int, y: Int) {

  val name: String = "Mudry"

  private val position: Array[Int] = Array(x, y)

  def getPosition(): Array[Int] = {

    return position

  }

  def changePosition(x: Int, y: Int) = {

    position(0) += x
    position(1) += y

  }

}
