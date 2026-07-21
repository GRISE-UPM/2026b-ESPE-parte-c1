# Conversación con el LLM para la programación

## Usuario

Implementa la clase `File` de acuerdo con la especificación adjunta. El constructor debe inicializar una lista de contenido vacía y conservar el tipo y la ubicación. `addProperty` debe aceptar pares `clave=valor`, `addImageBytes` debe aceptar caracteres de 8 bits y `removeContent` debe eliminar caracteres desde el final. Deben respetarse las excepciones indicadas y no deben modificarse las demás clases.

## LLM

La implementación puede organizarse de esta manera:

1. El constructor crea un `ArrayList<Character>` vacío y asigna `type` y `location`.
2. `addProperty` comprueba primero si el contenido es `null`, después el tipo del archivo y finalmente el formato. Se considera válido un único separador `=` con una clave y un valor no vacíos.
3. `addImageBytes` comprueba el contenido nulo, el tipo del archivo y que todos los caracteres estén en el intervalo de 8 bits, es decir, que no superen 255.
4. Ambos métodos añaden los caracteres solamente después de completar todas las validaciones. De este modo, una excepción no deja contenido añadido parcialmente.
5. `removeContent` usa `clear()` cuando la cantidad solicitada alcanza o supera el tamaño y elimina una sublista final en los demás casos. Una cantidad cero o negativa no produce cambios.

Código propuesto para los métodos principales:

```java
public File(FileType type, Location location) {
    this.content = new ArrayList<Character>();
    this.type = type;
    this.location = location;
}

public void addProperty(char[] content)
        throws InvalidContentException, WrongFileTypeException {
    if (content == null) {
        throw new InvalidContentException();
    }
    if (type == FileType.IMAGE) {
        throw new WrongFileTypeException();
    }
    if (!isValidProperty(content)) {
        throw new InvalidContentException();
    }
    appendContent(content);
}

public void addImageBytes(char[] content)
        throws InvalidContentException, WrongFileTypeException,
        WrongEncodingException {
    if (content == null) {
        throw new InvalidContentException();
    }
    if (type == FileType.PROPERTY) {
        throw new WrongFileTypeException();
    }
    for (char value : content) {
        if (value > 255) {
            throw new WrongEncodingException();
        }
    }
    appendContent(content);
}

public void removeContent(int numberChars) {
    if (numberChars <= 0) {
        return;
    }
    if (numberChars >= content.size()) {
        content.clear();
        return;
    }
    content.subList(content.size() - numberChars, content.size()).clear();
}
```

Las validaciones auxiliares deben garantizar que una propiedad tenga exactamente un `=` y contenido a ambos lados, y que la adición preserve el orden de los caracteres.
