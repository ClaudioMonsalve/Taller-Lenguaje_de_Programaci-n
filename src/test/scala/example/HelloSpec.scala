package example

import example.Hello.RutExtendido

class HelloSpec extends munit.FunSuite {

  test("Debe extraer y validar correctamente un RUT bien formateado con puntos") {
    val resultado = "12.345.678-9".analizarYValidar()
    assertEquals(resultado, "VÁLIDO - Cuerpo: 12345678, Dígito: 9")
  }

  test("Debe extraer y validar correctamente un RUT sin puntos pero con guion") {
    val resultado = "12345678-K".analizarYValidar()
    assertEquals(resultado, "VÁLIDO - Cuerpo: 12345678, Dígito: K")
  }

  test("Debe rechazar un RUT cuyo cuerpo es demasiado corto (caso límite)") {
    val resultado = "1234-5".analizarYValidar()
    assertEquals(resultado, "INVÁLIDO - El cuerpo del RUT tiene un largo incorrecto")
  }

  test("Debe rechazar un RUT que no contenga el guion separador (error sintáctico)") {
    val resultado = "123456789".analizarYValidar()
    assertEquals(resultado, "INVÁLIDO - Error de sintaxis (Falta el guion o formato incorrecto)")
  }
}
