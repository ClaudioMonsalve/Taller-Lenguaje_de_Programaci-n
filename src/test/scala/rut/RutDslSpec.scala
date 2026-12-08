package rut

import RutSintaxis._

class RutDslSpec extends munit.FunSuite {
  test("RUT válido con puntos y dígito numérico") {
    assertEquals("12.345.678-5".analizarYValidar(), RutValido("12345678", '5'))
  }
  test("RUT válido terminado en K (minúscula normalizada)") {
    assertEquals("20000003-k".analizarYValidar(), RutValido("20000003", 'K'))
  }
  test("RUT válido terminado en 0 (resto 11)") {
    assertEquals("10.000.004-0".analizarYValidar(), RutValido("10000004", '0'))
  }
  test("Sobrecarga por Type Class para tupla (Int, Char)") {
    assertEquals((12345678, '5').analizarYValidar(), RutValido("12345678", '5'))
  }
  test("Rechaza dígito verificador matemáticamente incorrecto") {
    assertEquals(
      "12.345.678-9".analizarYValidar(),
      RutInvalido("Dígito verificador incorrecto (se esperaba 5)")
    )
  }
  test("Rechaza letras en el cuerpo") {
    assert("abcdefg-z".analizarYValidar().isInstanceOf[RutInvalido])
  }
  test("Rechaza guion extra al final") {
    assert("1234567-8-".analizarYValidar().isInstanceOf[RutInvalido])
  }
  test("Rechaza puntos mal posicionados") {
    assert("1.2.3.4.5.6.7-8".analizarYValidar().isInstanceOf[RutInvalido])
  }
  test("Rechaza cuerpo demasiado corto") {
    assertEquals(
      "1234-5".analizarYValidar(),
      RutInvalido("El cuerpo del RUT tiene un largo incorrecto")
    )
  }
  test("Rechaza cadena sin guion ni vacía") {
    assert("123456789".analizarYValidar().isInstanceOf[RutInvalido])
    assert("".analizarYValidar().isInstanceOf[RutInvalido])
  }
  test("Rechaza entrada nula y tupla con cuerpo negativo") {
    val nulo: String = null
    assert(nulo.analizarYValidar().isInstanceOf[RutInvalido])
    assertEquals(
      (-1234567, '5').analizarYValidar(),
      RutInvalido("El cuerpo del RUT debe ser positivo")
    )
  }
}
