package rut

import RutSintaxis._

object Main extends App {
  println("--- PROTOTIPO: DSL DE VALIDACIÓN Y PARSING DE RUT ---")

  val casos = List(
    "12.345.678-5",
    "20000003-k",
    "12.345.678-9",
    "1234-5",
    "123456789"
  )

  casos.foreach { r =>
    println(s"Analizando '$r': ${r.analizarYValidar()}")
  }

  println(s"Analizando tupla (12345678, '5'): ${(12345678, '5').analizarYValidar()}")
}
