# **Pruebas Unitarias JUnit para Clase File**

[https://gemini.google.com/app/9193405bb493cac8](https://gemini.google.com/app/9193405bb493cac8)

*User prompt: ahora en base al codigo en el pdf necesito que elabores las pruebas de unidad puramente en jUnit. entregame el codigo en texto. Hazlo en base a mi codigo actual package es.upm.grise.file; import static org.junit.jupiter.api.Assertions.\*; import java.nio.file.Path; import org.junit.jupiter.api.BeforeEach; import org.junit.jupiter.api.Test; import es.upm.grise.file.exceptions.\*; public class FileTest { private Location dummyLocation; @BeforeEach void setUp() { dummyLocation \= new Location(Path.of("test")); } @Test void testFileInitialization() { File file \= new File(FileType.PROPERTY, dummyLocation); assertNotNull(file.getContent(), "Content should not be null"); assertTrue(file.getContent().isEmpty(), "Content should be empty initially"); assertEquals(FileType.PROPERTY, file.getType()); assertEquals(dummyLocation, file.getLocation()); } // \--- Pruebas para addProperty \--- @Test void testAddPropertyValid() throws Exception { File file \= new File(FileType.PROPERTY, dummyLocation); char\[\] property \= "KEY=VALUE".toCharArray(); file.addProperty(property); assertEquals(9, file.getContent().size()); } @Test void testAddPropertyNullContentThrowsException() { File file \= new File(FileType.PROPERTY, dummyLocation); assertThrows(InvalidContentException.class, () \-\> file.addProperty(null)); } @Test void testAddPropertyWrongFileTypeThrowsException() { File file \= new File(FileType.IMAGE, dummyLocation); char\[\] property \= "KEY=VALUE".toCharArray(); assertThrows(WrongFileTypeException.class, () \-\> file.addProperty(property)); } @Test void testAddPropertyInvalidFormatThrowsException() { File file \= new File(FileType.PROPERTY, dummyLocation); char\[\] invalidProperty \= "KEYVALUE".toCharArray(); assertThrows(InvalidContentException.class, () \-\> file.addProperty(invalidProperty)); } // \--- Pruebas para addImageBytes \--- @Test void testAddImageBytesValid() throws Exception { File file \= new File(FileType.IMAGE, dummyLocation); char\[\] imageBytes \= new char\[\]{10, 20, 255}; file.addImageBytes(imageBytes); assertEquals(3, file.getContent().size()); } @Test void testAddImageBytesNullContentThrowsException() { File file \= new File(FileType.IMAGE, dummyLocation); assertThrows(InvalidContentException.class, () \-\> file.addImageBytes(null)); } @Test void testAddImageBytesWrongFileTypeThrowsException() { File file \= new File(FileType.PROPERTY, dummyLocation); char\[\] imageBytes \= new char\[\]{10, 20}; assertThrows(WrongFileTypeException.class, () \-\> file.addImageBytes(imageBytes)); } @Test void testAddImageBytesWrongEncodingThrowsException() { File file \= new File(FileType.IMAGE, dummyLocation); char\[\] invalidBytes \= new char\[\]{10, 300}; assertThrows(WrongEncodingException.class, () \-\> file.addImageBytes(invalidBytes)); } // \--- Pruebas para removeContent \--- @Test void testRemoveContentPartial() throws Exception { File file \= new File(FileType.PROPERTY, dummyLocation); file.addProperty("KEY=VALUE".toCharArray()); file.removeContent(3); assertEquals(6, file.getContent().size()); } @Test void testRemoveContentExceedingSizeEmptiesContentWithoutException() throws Exception { File file \= new File(FileType.PROPERTY, dummyLocation); file.addProperty("KEY=VALUE".toCharArray()); assertDoesNotThrow(() \-\> file.removeContent(20)); assertTrue(file.getContent().isEmpty()); } }*

Response: Aquí tienes la suite completa de pruebas unitarias puras en **JUnit 5**, estructurada y ampliada sobre tu código base.

Se han añadido pruebas adicionales para garantizar la cobertura de todos los requisitos especificados en el documento (como la acumulación consecutiva de contenidos, valores límite de codificación en imágenes e interacciones con removeContent).

`package es.upm.grise.file;`

`import static org.junit.jupiter.api.Assertions.*;`

`import java.nio.file.Path;`

`import org.junit.jupiter.api.BeforeEach;`  
`import org.junit.jupiter.api.DisplayName;`  
`import org.junit.jupiter.api.Nested;`  
`import org.junit.jupiter.api.Test;`

`import es.upm.grise.file.exceptions.*;`

`public class FileTest {`

    `private Location dummyLocation;`

    `@BeforeEach`  
    `void setUp() {`  
        `dummyLocation = new Location(Path.of("test"));`  
    `}`

    `// =========================================================================`  
    `// 1. Inicialización de la clase File`  
    `// =========================================================================`  
    `@Nested`  
    `@DisplayName("Pruebas de Inicialización")`  
    `class InitializationTests {`

        `@Test`  
        `@DisplayName("Inicializa el archivo con tipo, ubicación y lista de contenido vacía no nula")`  
        `void testFileInitialization() {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `assertNotNull(file.getContent(), "El contenido no debe ser nulo al instanciar");`  
            `assertTrue(file.getContent().isEmpty(), "El contenido debe estar vacío inicialmente");`  
            `assertEquals(FileType.PROPERTY, file.getType());`  
            `assertEquals(dummyLocation, file.getLocation());`  
        `}`  
    `}`

    `// =========================================================================`  
    `// 2. Método addProperty`  
    `// =========================================================================`  
    `@Nested`  
    `@DisplayName("Pruebas para addProperty")`  
    `class AddPropertyTests {`

        `@Test`  
        `@DisplayName("Añade una propiedad válida correctamente")`  
        `void testAddPropertyValid() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `char[] property = "KEY=VALUE".toCharArray();`  
            `file.addProperty(property);`  
            `assertEquals(9, file.getContent().size());`  
        `}`

        `@Test`  
        `@DisplayName("Anexa la nueva propiedad al contenido existente (acumulación)")`  
        `void testAddPropertyAppendsToExistingContent() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `file.addProperty("KEY1=VAL1".toCharArray()); // 9 chars`  
            `file.addProperty("KEY2=VAL2".toCharArray()); // 9 chars`  
            `assertEquals(18, file.getContent().size());`  
        `}`

        `@Test`  
        `@DisplayName("Lanza InvalidContentException si el parámetro es nulo")`  
        `void testAddPropertyNullContentThrowsException() {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `assertThrows(InvalidContentException.class, () -> file.addProperty(null));`  
        `}`

        `@Test`  
        `@DisplayName("Lanza WrongFileTypeException si el tipo de archivo es IMAGE")`  
        `void testAddPropertyWrongFileTypeThrowsException() {`  
            `File file = new File(FileType.IMAGE, dummyLocation);`  
            `char[] property = "KEY=VALUE".toCharArray();`  
            `assertThrows(WrongFileTypeException.class, () -> file.addProperty(property));`  
        `}`

        `@Test`  
        `@DisplayName("Lanza InvalidContentException si el formato no incluye el separador '='")`  
        `void testAddPropertyInvalidFormatThrowsException() {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `char[] invalidProperty = "KEYVALUE".toCharArray();`  
            `assertThrows(InvalidContentException.class, () -> file.addProperty(invalidProperty));`  
        `}`  
    `}`

    `// =========================================================================`  
    `// 3. Método addImageBytes`  
    `// =========================================================================`  
    `@Nested`  
    `@DisplayName("Pruebas para addImageBytes")`  
    `class AddImageBytesTests {`

        `@Test`  
        `@DisplayName("Añade bytes de imagen válidos dentro del rango [0, 255]")`  
        `void testAddImageBytesValid() throws Exception {`  
            `File file = new File(FileType.IMAGE, dummyLocation);`  
            `char[] imageBytes = new char[]{0, 10, 20, 255}; // Valores límite del rango`  
            `file.addImageBytes(imageBytes);`  
            `assertEquals(4, file.getContent().size());`  
        `}`

        `@Test`  
        `@DisplayName("Anexa los nuevos bytes de imagen al contenido existente")`  
        `void testAddImageBytesAppendsToExistingContent() throws Exception {`  
            `File file = new File(FileType.IMAGE, dummyLocation);`  
            `file.addImageBytes(new char[]{10, 20});`  
            `file.addImageBytes(new char[]{30, 40, 50});`  
            `assertEquals(5, file.getContent().size());`  
        `}`

        `@Test`  
        `@DisplayName("Lanza InvalidContentException si el parámetro es nulo")`  
        `void testAddImageBytesNullContentThrowsException() {`  
            `File file = new File(FileType.IMAGE, dummyLocation);`  
            `assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));`  
        `}`

        `@Test`  
        `@DisplayName("Lanza WrongFileTypeException si el tipo de archivo es PROPERTY")`  
        `void testAddImageBytesWrongFileTypeThrowsException() {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `char[] imageBytes = new char[]{10, 20};`  
            `assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(imageBytes));`  
        `}`

        `@Test`  
        `@DisplayName("Lanza WrongEncodingException si un carácter excede el valor 255 (> 255)")`  
        `void testAddImageBytesWrongEncodingThrowsException() {`  
            `File file = new File(FileType.IMAGE, dummyLocation);`  
            `char[] invalidBytes = new char[]{10, 256};`  
            `assertThrows(WrongEncodingException.class, () -> file.addImageBytes(invalidBytes));`  
        `}`  
    `}`

    `// =========================================================================`  
    `// 4. Método removeContent`  
    `// =========================================================================`  
    `@Nested`  
    `@DisplayName("Pruebas para removeContent")`  
    `class RemoveContentTests {`

        `@Test`  
        `@DisplayName("Elimina correctamente los últimos N caracteres solicitados")`  
        `void testRemoveContentPartial() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `file.addProperty("KEY=VALUE".toCharArray()); // 9 caracteres`  
            `file.removeContent(3);`  
            `assertEquals(6, file.getContent().size());`  
        `}`

        `@Test`  
        `@DisplayName("Vacía el contenido sin lanzar excepciones si numberChars excede el tamaño actual")`  
        `void testRemoveContentExceedingSizeEmptiesContentWithoutException() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `file.addProperty("KEY=VALUE".toCharArray());`  
            `assertDoesNotThrow(() -> file.removeContent(20));`  
            `assertTrue(file.getContent().isEmpty());`  
        `}`

        `@Test`  
        `@DisplayName("Vacía el contenido si numberChars es exactamente igual al tamaño actual")`  
        `void testRemoveContentExactSizeEmptiesContent() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `file.addProperty("KEY=VALUE".toCharArray()); // 9 caracteres`  
            `file.removeContent(9);`  
            `assertTrue(file.getContent().isEmpty());`  
        `}`

        `@Test`  
        `@DisplayName("No altera el contenido si numberChars es 0")`  
        `void testRemoveContentZero() throws Exception {`  
            `File file = new File(FileType.PROPERTY, dummyLocation);`  
            `file.addProperty("KEY=VALUE".toCharArray());`  
            `file.removeContent(0);`  
            `assertEquals(9, file.getContent().size());`  
        `}`  
    `}`  
`}`

### **Cambios destacados realizados:**

> * **Uso de @Nested y @DisplayName:** Permite organizar los tests por método evaluado, lo que genera reportes de prueba limpios y descriptivos en el IDE/Maven.  
> * **Prueba de acumulación de contenido:** Se añadieron pruebas para asegurar que invocar consecutivamente addProperty o addImageBytes concatena los datos al arreglo en lugar de sobreescribirlo.  
> * **Cobertura de valores límite:** Se incluyeron pruebas de límites (como char=0 y char=255 para imágenes, y numberChars=0 o numberChars \== size para eliminación).

---

