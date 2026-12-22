package Person

class Student(x: Int, y: Int) {

  val name: String = "Bob"

  private val position: Array[Int] = Array(x, y)

  def getPosition(): Array[Int] = {

    return position

  }

}
