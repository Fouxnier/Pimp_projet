package Grid

class Case(x: Int, y: Int) {

  val position: Array[Int] = Array(x, y)

  var sprite: Char = '*'





  //Gestion de l'occupation
  private var occuped: Boolean = false

  def getOccupation(): Boolean = {

    return occuped

  }

  def changeOccupation(): Unit ={

    occuped = !occuped
    sprite = '?'

  }

  private var studentPresented: Boolean = false
  private var playerPresented: Boolean = false

  def canPlayerGo(): Boolean = {

    return !occuped

  }

}
