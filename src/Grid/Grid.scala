package Grid
import Person._

class Grid(line: Int, column: Int) {


  //Constructeurs
  def this() = {
    this(8, 8)

  }



  //construire la grid
  private val grid: Array[Array[Case]] = Array.ofDim(line, column)

  for(l: Int <- 0 until grid.length){

    for(h: Int <- 0 until grid(l).length){

      grid(l)(h) = new Case(l, h)

    }

  }



  //Getter
  def getSizeOfGrid(): (Int, Int) ={

    return (grid.length, grid(0).length)

  }

  def getCase(line: Int, column: Int): Case = {

    return grid(line)(column)

  }



  //Students
  private val nbrOfStudent: Int = placeStudent()

  private val students: Array[Student] = getListOfStudents()

  private def placeStudent(): Int = {

    var nbrOfStudent: Int = 0

    for(l: Int <- 0 until grid.length){

      for(h: Int <- 0 until grid(l).length){

        if(l > 0 && h > 0 && l < grid.length -1 && h < grid(0).length -1){

          if(l%3 == 0 && h%3 == 0){ // avoir 2 espace qui sépare les etudiants

            grid(l)(h).setOccupation()
            nbrOfStudent += 1

          }

        }

      }

    }

    return nbrOfStudent

  }

  private def getListOfStudents(): Array[Student] = {

    val stud: Array[Student] = Array.ofDim(nbrOfStudent)
    var currentNbr: Int = nbrOfStudent

    for(l: Int <- 0 until grid.length){

      for(h: Int <- 0 until grid(l).length){

        val currentStud: Option[Student] = grid(l)(h).getStudent()

        if(currentStud.isDefined){

          stud(stud.length - currentNbr) = currentStud.get
          currentNbr -= 1

        }

      }

    }

    return stud

  }



  //Profs
  private val prof: Prof = placeProf(Array(0,0))

  private def placeProf(position: Array[Int]): Prof = {

    val actualCase: Case = grid(position(0))(position(1))

    if(actualCase.getOccupation()){
      println("ERROR impossible de placer le prof")
    }

    actualCase.setOccupation(false)

    val hasProf: Option[Prof] = actualCase.getProf()

    if(hasProf.isEmpty){

      println("ERROR IL N'Y A PAS DE PROF DANS LA CASE")

    }

    return hasProf.get

  }



  //Usable Functions
  def getAroundACase(currentCase: Case, rayon: Int = 1): Array[Case] = {

    val aroundCase: Array[Case] = Array.ofDim(rayon*8)
    var nbr: Int = 0

    val currentPosition: Array[Int] = currentCase.getPosition()

    for(i: Int <- -rayon to rayon){

      for(j: Int <- -rayon to rayon){



        val newCase: Case = grid(currentPosition(0) +i)(currentPosition(1) + j)

        if(newCase != currentCase){
          aroundCase(nbr) = newCase
          nbr += 1
        }


      }

    }

    return aroundCase

  }

  def moveProf(xValue: Int, yValue: Int): Unit = {

    val profPosition: Array[Int] = prof.getPosition()

    //println(s"Prof position: (${profPosition(0)}, ${profPosition(1)})")

    var newCaseForProf: Case = grid(profPosition(0))(profPosition(1))
    //println(s"New case: (${profPosition(0)+ yValue}, ${profPosition(1)+ xValue})")
    var currentCaseWithProf: Case = grid(profPosition(0))(profPosition(1))
    //println(s"current case: (${profPosition(0)}, ${profPosition(1)})")

    try{

      newCaseForProf= grid(profPosition(0) + yValue)(profPosition(1) + xValue)

      if(newCaseForProf.canProfGo()){
        currentCaseWithProf.freeOccupation()
        newCaseForProf.setOccupation(false)
        prof.changePosition(yValue, xValue)
      }

      //THROW A EXCEPTION SI ON PEUT PAS ALLER ??




    }
    catch {
      case e: Exception => println("CANT FIND NEXT CASE"); e.printStackTrace()
    }


  }



  //Debug
  def showStudents(): String = {

    var text: String = ""


    for(s: Student <- students){

      text += (students.indexOf(s)+ 1) +  ". " + s.name + "\n"

    }

    return text

  }

  def showGridOnConsole(): String = {

    var text: String = ""

    for(l: Int <- 0 until grid.length){

      for(h: Int <- 0 until grid(l).length){

        text += grid(l)(h).getSymbol()

      }

      text += "\n"

    }

    return text

  }


}


