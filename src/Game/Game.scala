package Game

import Grid._

object Game extends App {

  //Taille minimum de 8 pour 4 etudiant

  val newGrid: Grid = new Grid(8, 8)

  println(newGrid.showGridOnConsole())
  println(newGrid.showStudents())

}
