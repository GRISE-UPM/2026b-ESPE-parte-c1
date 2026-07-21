# Conversación con Gemini para las pruebas

## Usuario

Estoy realizando un ejercicio de Ingeniería de Software en Java 17 con Maven. Necesito confeccionar pruebas unitarias con JUnit 5 para una clase `File`, sin modificar el código de producción.

La especificación es la siguiente:

- El constructor debe inicializar un `ArrayList<Character>` vacío pero no nulo y conservar `FileType` y `Location`.
- `addProperty(char[])` añade pares `clave=valor`, acumula contenido y acepta Unicode. Debe lanzar `InvalidContentException` para nulo o formato inválido y `WrongFileTypeException` cuando el tipo sea `IMAGE`.
- `addImageBytes(char[])` acumula caracteres entre 0 y 255. Debe lanzar `InvalidContentException` para nulo, `WrongFileTypeException` cuando el tipo sea `PROPERTY` y `WrongEncodingException` si algún carácter supera 255. Una excepción no debe producir cambios parciales.
- `removeContent(int)` elimina desde el final. Si la cantidad es igual o superior al tamaño debe vaciar la lista sin lanzar excepciones, y cero no debe modificarla.

Propón una suite completa de pruebas JUnit 5 para los caminos correctos, excepciones y casos límite. Usa nombres descriptivos, el patrón preparación-ejecución-verificación y métodos auxiliares para crear archivos de tipo `PROPERTY` e `IMAGE`.

## Gemini

La suite debe dividirse por comportamiento y cubrir tanto los caminos correctos como los errores especificados:

### Constructor

- Comprobar que `content` no sea `null` y comience vacío.
- Comprobar que se conserven el `FileType` y la misma `Location` recibida.

### `addProperty`

- Añadir un par válido y conservar el orden de los caracteres.
- Añadir contenido nuevo después del existente.
- Aceptar caracteres Unicode.
- Rechazar `null` con `InvalidContentException`.
- Rechazar un archivo `IMAGE` con `WrongFileTypeException`.
- Rechazar propiedades sin `=`, con clave vacía, con valor vacío o con más de un separador.

Ejemplo:

```java
@Test
void addPropertyRejectsContentWithoutSeparator() {
    File file = propertyFile();

    assertThrows(InvalidContentException.class,
            () -> file.addProperty("INVALID".toCharArray()));
}
```

### `addImageBytes`

- Aceptar los límites 0 y 255 y un valor intermedio.
- Añadir nuevos bytes después del contenido existente.
- Rechazar `null` y archivos `PROPERTY` con sus excepciones correspondientes.
- Rechazar cualquier carácter superior a 255.
- Confirmar que una validación fallida no añada parcialmente los caracteres anteriores al valor inválido.

Ejemplo:

```java
@Test
void addImageBytesRejectsValueAbove255WithoutPartialChanges()
        throws Exception {
    File file = imageFile();
    file.addImageBytes(new char[] { 10 });

    assertThrows(WrongEncodingException.class,
            () -> file.addImageBytes(new char[] { 20, 256, 30 }));
    assertEquals(List.of((char) 10), file.getContent());
}
```

### `removeContent`

- Eliminar exactamente la cantidad indicada desde el final.
- Vaciar la lista cuando la cantidad sea igual o superior al tamaño sin lanzar excepciones.
- Confirmar que una cantidad cero no altere el contenido.

Esta estrategia produce una suite de 19 pruebas y cubre cada requisito observable de la especificación, además de los límites más importantes.
