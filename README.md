# Taller de Extensión Sintáctica en Scala: DSL Validador de RUT

Este repositorio contiene el prototipo práctico del trabajo de investigación para la asignatura de **Lenguajes de Programación** (Universidad Católica del Norte).

## Descripción del Proyecto
El proyecto implementa un Lenguaje de Dominio Específico (DSL) para el análisis sintáctico y validación matemática (algoritmo Módulo 11) de RUTs chilenos. Se utilizan técnicas de metaprogramación ligera y sobrecarga segura de tipos propias de Scala:

* **Clases Implícitas (`AnyVal`) y Type Classes (`Validable[A]`):** Se inyecta el método `.analizarYValidar()` mediante `ValidableOps[A] extends AnyVal` sobre cualquier tipo que disponga de una instancia implícita `Validable[A]` (por defecto `String` y `(Int, Char)`), retornando el ADT `ResultadoRut` (`RutValido` / `RutInvalido`). Ej.: `"12.345.678-5".analizarYValidar()` o `(12345678, '5').analizarYValidar()`.
* **Pattern Matching y Extra
ctor Objects (`ParserRut`):** Se construye un analizador sintáctico mediante `unapply` y expresiones regulares estrictas para descomponer la cadena en cuerpo y dígito verificador antes de aplicar la validación Módulo 11.

## Estructura Principal
* `src/main/scala/rut/RutDsl.scala`: Definición del ADT `ResultadoRut`, extractor `ParserRut`, Type Class `Validable[A]` (con algoritmo Módulo 11) y sintaxis implícita `RutSintaxis`.
* `src/main/scala/rut/Main.scala`: Punto de entrada de demostración por consola.
* `src/test/scala/rut/RutDslSpec.scala`: Suite de pruebas unitarias en MUnit.

## Requisitos del Entorno
* [Scala](https://www.scala-lang.org/) (Probado en versión 2.13+)
* [sbt](https://www.scala-sbt.org/) (Scala Build Tool)

## Instrucciones de Ejecución

Para iniciar el entorno y ejecutar el prototipo de validación en la consola:

    sbt run

Para ejecutar la suite de pruebas unitarias (configurada con el framework MUnit) que evalúa casos válidos, casos límite y errores de sintaxis:

    sbt test

## Autores
* **Claudio Monsalve**
* **Jaime Araya**
* **Mauricio Muñoz**
