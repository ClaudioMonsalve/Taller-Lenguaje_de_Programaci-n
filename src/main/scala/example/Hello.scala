package example

object Hello extends App {

  // 1. ANALIZADOR SINTÁCTICO (Prototipo del Parser)
  // Utiliza Pattern Matching
  object ParserRut {
    def unapply(rutCompleto: String): Option[(String, String)] = {
      val partes = rutCompleto.split("-")

      // Un RUT formateado debe tener exactamente dos partes separadas por guion
      if (partes.length == 2 && partes(0).nonEmpty && partes(1).nonEmpty) {
        Some((partes(0), partes(1))) // Retorna una tupla (Cuerpo, DigitoVerificador)
      } else {
        None
      }
    }
  }

  // 2. INTERFAZ SINTÁCTICA (Clases de Extensión)
  // Se inyecta al tipo nativo String de Scala para redefinir el flujo de validación.
  implicit class RutExtendido(val rut: String) extends AnyVal {

    def analizarYValidar(): String = {
      // Limpieza previa de puntos para estandarizar la entrada
      val rutLimpio = rut.replace(".", "").trim.toUpperCase

      // El analizador sintáctico procesa la cadena
      rutLimpio match {
        case ParserRut(cuerpo, digito) =>
          // Validación del dominio de negocio (largo válido de un RUT en Chile)
          if (cuerpo.length >= 7 && cuerpo.length <= 8)
            s"VÁLIDO - Cuerpo: $cuerpo, Dígito: $digito"
          else
            "INVÁLIDO - El cuerpo del RUT tiene un largo incorrecto"

        case _ =>
          "INVÁLIDO - Error de sintaxis (Falta el guion o formato incorrecto)"
      }
    }
  }

  // 3. EJECUCIÓN DEL PROTOTIPO
  println("--- PROTOTIPO: DSL DE VALIDACIÓN Y PARSING DE RUT ---")

  val rutCorrecto = "12.345.678-9"
  val rutSinPuntos = "12345678-K"
  val rutMalo = "1234-5"
  val rutSinGuion = "123456789"

  // Se llama al método de extensión como si fuera nativo de la clase String
  println(s"Analizando '$rutCorrecto': ${rutCorrecto.analizarYValidar()}")
  println(s"Analizando '$rutSinPuntos': ${rutSinPuntos.analizarYValidar()}")
  println(s"Analizando '$rutMalo': ${rutMalo.analizarYValidar()}")
  println(s"Analizando '$rutSinGuion': ${rutSinGuion.analizarYValidar()}")
}
