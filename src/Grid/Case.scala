package Grid
import Person._

class Case(x: Int, y: Int) {

  private val position: Array[Int] = Array(x, y)

  def getPosition(): Array[Int] = {

    return position

  }

  private var symbol: Char = '*'

  def getSymbol(): Char = {

    return symbol

  }


  //Occupants
  private var student: Option[Student] = None

  def getStudent(): Option[Student] = { //Pourra servir a savoir si c'est un etudiant ou le prof

    return student

  }

  private var prof: Option[Prof] = None

  def getProf(): Option[Prof] = {

    return prof

  }



  //Gestion de l'occupation
  private var occuped: Boolean = false

  def getOccupation(): Boolean = {

    return occuped

  }

  def freeOccupation(): Unit = {

    occuped = false
    symbol = '*'

  }

  def canProfGo(): Boolean = {

    return !occuped

  }

  def setOccupation(isStudent: Boolean = true): Unit ={

    occuped = true
    if(isStudent){
      student = Some(new Student(position(0), position(1)))
      symbol = 's'
    }
    else{
      symbol = 'p'
      prof = Some(new Prof(position(0), position(1)))
    }


  }




}
