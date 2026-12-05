# Taller de Extensión Sintáctica en Scala: DSL Validador de RUT

Este repositorio contiene el prototipo práctico del trabajo de investigación para la asignatura de **Lenguajes de Programación** (Universidad Católica del Norte).

## Descripción del Proyecto
El proyecto implementa un Lenguaje de Dominio Específico (DSL) para la validación y el análisis de RUTs chilenos. Se utilizan técnicas de metaprogramación ligera propias de Scala para alterar la sintaxis estándar del lenguaje, específicamente:

* **Clases Implícitas (Métodos de Extensión):** Se inyecta el comportamiento de validación directamente sobre la clase nativa `String` utilizando `extends AnyVal` para optimizar el rendimiento (ej. `"12.345.678-9".analizarYValidar()`).
* **Pattern Matching y Extractor Objects:** Se construye un analizador sintáctico (Parser) mediante el método `unapply` para descomponer la cadena de texto de forma segura y extraer el cuerpo y el dígito verificador.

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
