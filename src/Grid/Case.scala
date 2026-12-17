package Grid
import Person._

class Case(x: Int, y: Int) {

  val position: Array[Int] = Array(x, y)

  var sprite: Char = '*'

  var student: Option[Student] = None



  //Gestion de l'occupation
  private var occuped: Boolean = false

  def getOccupation(): Boolean = {

    return occuped

  }

  def canPlayerGo(): Boolean = {

    return !occuped

  }

  def setOccupation(isStudent: Boolean = true): Unit ={

    occuped = true
    if(isStudent){
      student = Some(new Student())
      sprite = 's'
    }
    else{
      sprite = 'p'
    }


  }

  //Gestion Student
  def getStudent(): Option[Student] = { //Pourra servir a savoir si c'est un etudiant ou le prof

    return student

  }


}
