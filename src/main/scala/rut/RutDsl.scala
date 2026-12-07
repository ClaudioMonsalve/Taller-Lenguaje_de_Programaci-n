package rut

sealed trait ResultadoRut
case class RutValido(cuerpo: String, digito: Char) extends ResultadoRut
case class RutInvalido(motivo: String) extends ResultadoRut

object ParserRut {
  private val ConPuntosRegex = """^\d{1,2}\.\d{3}\.\d{3}$""".r
  private val SinPuntosRegex = """^\d+$""".r
  private val DvRegex        = """^[0-9K]$""".r

  def unapply(rutCompleto: String): Option[(String, Char)] = {
    if (rutCompleto == null) return None
    val partes = rutCompleto.trim.toUpperCase.split("-", -1)
    if (partes.length != 2) return None

    val rawCuerpo = partes(0)
    val rawDv     = partes(1)

    val cuerpoValido =
      if (rawCuerpo.contains(".")) ConPuntosRegex.pattern.matcher(rawCuerpo).matches()
      else SinPuntosRegex.pattern.matcher(rawCuerpo).matches()

    val dvValido = DvRegex.pattern.matcher(rawDv).matches()

    if (cuerpoValido && dvValido) Some((rawCuerpo.replace(".", ""), rawDv.head))
    else None
  }
}

trait Validable[A] {
  def validar(valor: A): ResultadoRut
}

object Validable {
  def calcularDV(cuerpo: String): Char = {
    val suma = cuerpo.reverse.zipWithIndex.foldLeft(0) { case (acc, (ch, idx)) =>
      val factor = (idx % 6) + 2
      acc + ch.asDigit * factor
    }
    (11 - (suma % 11)) match {
      case 11 => '0'
      case 10 => 'K'
      case n  => ('0' + n).toChar
    }
  }

  private def validarPartes(cuerpo: String, dv: Char): ResultadoRut = {
    if (cuerpo.length < 7 || cuerpo.length > 8)
      RutInvalido("El cuerpo del RUT tiene un largo incorrecto")
    else {
      val dvEsperado = calcularDV(cuerpo)
      if (dvEsperado != dv)
        RutInvalido(s"Dígito verificador incorrecto (se esperaba $dvEsperado)")
      else
        RutValido(cuerpo, dv)
    }
  }

  implicit val validableString: Validable[String] = (rut: String) =>
    rut match {
      case ParserRut(cuerpo, dv) => validarPartes(cuerpo, dv)
      case _ =>
        RutInvalido("Error de sintaxis (formato esperado: XX.XXX.XXX-D o XXXXXXXX-D)")
    }

  implicit val validableTupla: Validable[(Int, Char)] = { case (num, dv) =>
    if (num <= 0)
      RutInvalido("El cuerpo del RUT debe ser positivo")
    else
      validarPartes(num.toString, dv.toUpper)
  }
}

object RutSintaxis {
  implicit class ValidableOps[A](val valor: A) extends AnyVal {
    def analizarYValidar()(implicit v: Validable[A]): ResultadoRut = v.validar(valor)
  }
}