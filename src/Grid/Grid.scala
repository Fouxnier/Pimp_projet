package Grid

class Grid(line: Int, column: Int) {

  val grid: Array[Array[Case]] = Array.ofDim(line, column)

  for(l: Int <- 0 until grid.length){

    for(h: Int <- 0 until grid(l).length){

      grid(l)(h) = new Case(l, h)

    }

  }


  placeStudent()

  def placeStudent(): Unit = {

    for(l: Int <- 0 until grid.length){

      for(h: Int <- 0 until grid(l).length){

        if(l > 1 && h > 1 && l < grid.length -1 && h < grid(0).length -1){

          if(l%3 == 0 && h%3 == 0){ // avoir 2 espace qui sépare les etudiants

            grid(l)(h).changeOccupation()

          }

        }

      }

    }

  }


  //PLUS TARD
/*

  def CheckAroundACase(currentCase: Case, rayon: Int): Array[Case] = {

    val aroundCase: Array[Case] = Array.ofDim(rayon*2 + 1)

    for(i: Int <- -rayon to rayon ){

      for(j: Int <- -rayon to rayon){



      }

    }

    return Array.empty

  }


 */


  def showGridOnConsole(): String = {

    var text: String = ""

    for(l: Int <- 0 until grid.length){

      for(h: Int <- 0 until grid(l).length){

        text += grid(l)(h).sprite

      }

      text += "\n"

    }

    return text

  }


}


