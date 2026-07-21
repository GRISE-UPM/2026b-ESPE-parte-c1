# Conversación con Gemini para la programación

## Usuario

Estoy realizando un ejercicio de Ingeniería de Software en Java 17 con Maven. Necesito implementar la clase `File` sin modificar las clases `FileType`, `Location` ni las excepciones existentes.

La clase tiene los atributos `ArrayList<Character> content`, `FileType type` y `Location location`. La especificación exige lo siguiente:

- El constructor debe crear un `content` vacío pero no nulo, y guardar el tipo y la ubicación recibidos.
- `addProperty(char[] content)` debe añadir al contenido existente un par `clave=valor`. Si el argumento es nulo debe lanzar `InvalidContentException`; si el archivo es `IMAGE`, `WrongFileTypeException`; y si el formato no es un único `=` con clave y valor no vacíos, `InvalidContentException`.
- `addImageBytes(char[] content)` debe añadir caracteres que representen bytes de una imagen PNG. Si el argumento es nulo debe lanzar `InvalidContentException`; si el archivo es `PROPERTY`, `WrongFileTypeException`; y si algún carácter supera 255, `WrongEncodingException`.
- Las validaciones deben completarse antes de añadir datos para evitar modificaciones parciales.
- `removeContent(int numberChars)` debe eliminar caracteres desde el final. Si la cantidad es igual o superior al tamaño, debe vaciar la lista sin lanzar excepciones. Para cero o cantidades negativas no debe realizar cambios.

Proporciona una explicación breve y el código de los métodos necesarios, usando métodos privados auxiliares si ayudan a evitar duplicación.

## Gemini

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
