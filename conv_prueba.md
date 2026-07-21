# Conversación con Gemini - Pruebas Unitarias

## Creación de pruebas

Se utilizaron pruebas unitarias con JUnit 5 para validar el
comportamiento de la clase File.
Link del chat: https://share.gemini.google/QdrOnNKKfEmN

## Archivo probado

src/test/java/es/upm/grise/file/FileTest.java

## Pruebas realizadas

### Constructor

Se verificó:

-   Creación correcta del objeto.
-   Inicialización del contenido.
-   Asignación del tipo.
-   Asignación de la ubicación.

### addProperty()

Se probaron:

Caso correcto:

nombre=Juan

Casos incorrectos:

-   Contenido sin formato clave=valor.
-   Archivo de tipo IMAGE.
-   Contenido inválido.

### addImageBytes()

Se verificó:

Caso correcto:

-   Valores entre 0 y 255.

Caso incorrecto:

-   Valores superiores a 255 generan WrongEncodingException.
-   Archivo PROPERTY no acepta bytes de imagen.

### removeContent()

Se verificó:

-   Eliminación desde el final.
-   Conservación del contenido restante.
-   Funcionamiento con cantidades válidas.

## Correcciones realizadas

Durante la revisión se corrigieron:

-   Creación de Location usando Path:

    new Location(Path.of("prueba.txt"))

-   Validación de encoding utilizando:

    (char)256

-   Datos de prueba de propiedades utilizando formato:

    clave=valor

## Resultado final

Las pruebas permiten comprobar que la implementación de File cumple con
los requisitos solicitados.
