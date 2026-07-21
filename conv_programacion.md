# Conversación con Gemini - Implementación de Programación

## Análisis del proyecto

Se utilizó Gemini como asistente para analizar el proyecto Java
proporcionado y comprender la estructura existente antes de realizar las
implementaciones solicitadas. 

Link del chat: https://share.gemini.google/QdrOnNKKfEmN

Gemini identificó:

* Proyecto Java con Maven.
* Paquete principal: es.upm.grise.file
* Clases principales:

  * File.java
  * FileUtils.java
  * Location.java
  * FileType.java
* Excepciones:

  * InvalidContentException
  * WrongEncodingException
  * WrongFileTypeException

La clase principal modificada fue:

src/main/java/es/upm/grise/file/File.java

## Implementación realizada

Se implementaron los siguientes métodos:

* Constructor File(FileType type, Location location)
* addProperty()
* addImageBytes()
* removeContent()

## Constructor

Se inicializó el atributo content mediante:

ArrayList`<Character>`{=html}

Además se asignaron correctamente los atributos type y location
recibidos.

## addProperty()

Se implementaron validaciones para:

* Contenido null.
* Tipo incorrecto de archivo.
* Formato clave=valor.

La propiedad únicamente se agrega después de validar completamente la
información.

## addImageBytes()

Se implementaron validaciones para:

* Contenido null.
* Tipo de archivo incorrecto.
* Valores fuera del rango permitido de bytes.

Los valores válidos se encuentran entre:

0 y 255

## removeContent()

Se implementó la eliminación de caracteres desde el final del contenido
considerando:

* Eliminación parcial.
* Eliminación completa.
* Cantidades mayores al contenido.
* Valores negativos o cero.

## Archivos modificados

* src/main/java/es/upm/grise/file/File.java
* src/test/java/es/upm/grise/file/FileTest.java
* pom.xml

