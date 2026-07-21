# Conversación con el LLM para las pruebas

## Usuario

Confecciona pruebas unitarias con JUnit 5 para la clase `File` implementada según la especificación. Las pruebas deben verificar el constructor, `addProperty`, `addImageBytes` y `removeContent`, incluidas las excepciones y los casos límite. No modifiques el código de producción para facilitar las pruebas.

## LLM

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
