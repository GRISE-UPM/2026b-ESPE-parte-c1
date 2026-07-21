# **Instrucciones para pruebas JUnit**

[https://gemini.google.com/app/cac966fa62f3c597](https://gemini.google.com/app/cac966fa62f3c597)

*User prompt: Necesito que leas las instrucciones del pdf adjunto tanto para ESP-Intrucciones que contiene las directrices de lo que se debe hacer, como ESP-FileSpecification que es el proyecto del que se debe hacer las pruebas de unidad en Junit usando puramente JUnit . Dame las instrucciones paso a paso. Hazlo en texto para tus respuestas. Debes dar instrucciones para los puntos que no puedas realizar y para los puntos que impliquen codigo debes darlos solo en texto como respuesta y editar las clases correspondientes*

Response: A continuación se presenta la guía paso a paso para completar la tarea, dividida según los requerimientos solicitados en la especificación e instrucciones.

### **Paso 1: Realizar el Fork del Repositorio**

> 1. Accede en tu navegador a la URL del repositorio original: \[https://github.com/GRISE-UPM/2026b-ESPE-parte-c1\](https://github.com/GRISE-UPM/2026b-ESPE-parte-c1).  
> 2. En la esquina superior derecha de la página de GitHub, haz clic en el botón **Fork**.  
> 3. Confirma la creación del fork en tu cuenta personal de GitHub.

### **Paso 2: Clonar el Repositorio Localmente**

> 1. Abre tu terminal o consola de comandos.  
> 2. Clona tu repositorio forkeado ejecutando el siguiente comando (reemplaza \<tu-usuario\> por tu usuario de GitHub):  
>    `git clone https://github.com/<tu-usuario>/2026b-ESPE-parte-c1.git`  
>    `cd 2026b-ESPE-parte-c1`

### **Paso 3 y 4: Crear README.md y Realizar el Primer Commit**

> 1. Crea un archivo llamado README.md en la raíz del proyecto con tu nombre y apellidos.  
> 2. Agrega y guarda el archivo con un mensaje de commit significativo:  
>    `git add README.md`  
>    `git commit -m "docs: add README.md with student credentials"`

### **Paso 5: Implementación del Código de la Clase File y Excepciones**

A continuación se detalla el código necesario conforme a la especificación funcional. Crea o edita las clases en el paquete correspondiente de tu proyecto Java:

#### **1\. Excepciones Personalizadas**

Crea los archivos de excepción si no existen en el proyecto:

`// InvalidContentException.java`  
`public class InvalidContentException extends Exception {`  
    `public InvalidContentException(String message) {`  
        `super(message);`  
    `}`  
`}`

`// WrongFileTypeException.java`  
`public class WrongFileTypeException extends Exception {`  
    `public WrongFileTypeException(String message) {`  
        `super(message);`  
    `}`  
`}`

`// WrongEncodingException.java`  
`public class WrongEncodingException extends Exception {`  
    `public WrongEncodingException(String message) {`  
        `super(message);`  
    `}`  
`}`

#### **2\. Clase File.java**

Implementa la lógica exigida para la clase File:

`import java.util.ArrayList;`

`public class File {`  
    `private ArrayList<Character> content;`  
    `private FileType type;`  
    `private Location location;`

    `public File(FileType type, Location location) {`  
        `this.content = new ArrayList<>(); // Vacío pero no null[cite: 1]`  
        `this.type = type;                 // Asignado al parámetro[cite: 1]`  
        `this.location = location;         // Asignado al parámetro[cite: 1]`  
    `}`

    `public ArrayList<Character> getContent() {`  
        `return content;`  
    `}`

    `public FileType getType() {`  
        `return type;`  
    `}`

    `public Location getLocation() {`  
        `return location;`  
    `}`

    `public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {`  
        `// Validar si el contenido es null[cite: 1]`  
        `if (content == null) {`  
            `throw new InvalidContentException("Content cannot be null");`  
        `}`

        `// Validar el tipo de archivo[cite: 1]`  
        `if (this.type == FileType.IMAGE) {`  
            `throw new WrongFileTypeException("Cannot add property to an IMAGE file");`  
        `}`

        `// Validar formato clave=valor[cite: 1]`  
        `String strContent = new String(content);`  
        `if (!strContent.contains("=") || strContent.indexOf('=') == 0 || strContent.indexOf('=') == strContent.length() - 1) {`  
            `throw new InvalidContentException("Content does not follow key=value format");`  
        `}`

        `// Añadir al contenido existente[cite: 1]`  
        `for (char c : content) {`  
            `this.content.add(c);`  
        `}`  
    `}`

    `public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {`  
        `// Validar si el contenido es null[cite: 1]`  
        `if (content == null) {`  
            `throw new InvalidContentException("Content cannot be null");`  
        `}`

        `// Validar el tipo de archivo[cite: 1]`  
        `if (this.type == FileType.PROPERTY) {`  
            `throw new WrongFileTypeException("Cannot add image bytes to a PROPERTY file");`  
        `}`

        `// Validar que los caracteres estén en el rango [0, 255][cite: 1]`  
        `for (char c : content) {`  
            `if (c > 255) {`  
                `throw new WrongEncodingException("Character value exceeds 255");`  
            `}`  
        `}`

        `// Añadir al contenido existente[cite: 1]`  
        `for (char c : content) {`  
            `this.content.add(c);`  
        `}`  
    `}`

    `public void removeContent(int numberChars) {`  
        `if (numberChars >= this.content.size()) {`  
            `// Vaciar el contenido si numberChars es mayor o igual al tamaño actual[cite: 1]`  
            `this.content.clear();`  
        `} else if (numberChars > 0) {`  
            `// Eliminar los últimos numberChars[cite: 1]`  
            `for (int i = 0; i < numberChars; i++) {`  
                `this.content.remove(this.content.size() - 1);`  
            `}`  
        `}`  
    `}`

    `public long getCRC32() {`  
        `// Método según diagrama UML[cite: 1]`  
        `return 0L;`  
    `}`

    `public long getDiskSize() {`  
        `// Método según diagrama UML[cite: 1]`  
        `return this.content.size();`  
    `}`  
`}`

### **Paso 6: Registrar Conversación de Código y Realizar Commit**

> 1. Exporta el historial de esta conversación en un archivo con nombre conv\_programacion.txt (o .md) dentro de la raíz del proyecto.  
> 2. Agrega los archivos e incrementa el control de versiones con un commit significativo:  
>    `git add .`  
>    `git commit -m "feat: implement File class methods and custom exceptions"`

### **Paso 7: Confección de las Pruebas Unitarias en JUnit**

Crea la clase de prueba FileTest.java para verificar todas las reglas de negocio descritas en la especificación:

`import org.junit.jupiter.api.BeforeEach;`  
`import org.junit.jupiter.api.Test;`  
`import static org.junit.jupiter.api.Assertions.*;`

`public class FileTest {`

    `private Location dummyLocation;`

    `@BeforeEach.`  
    `void setUp() {`  
        `dummyLocation = new Location();`  
    `}`

    `@Test`  
    `void testFileInitialization() {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `assertNotNull(file.getContent(), "Content should not be null");[cite: 1]`  
        `assertTrue(file.getContent().isEmpty(), "Content should be empty initially");[cite: 1]`  
        `assertEquals(FileType.PROPERTY, file.getType());[cite: 1]`  
        `assertEquals(dummyLocation, file.getLocation());[cite: 1]`  
    `}`

    `// --- Pruebas para addProperty ---`

    `@Test`  
    `void testAddPropertyValid() throws Exception {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `char[] property = "KEY=VALUE".toCharArray();`  
        `file.addProperty(property);`  
        `assertEquals(9, file.getContent().size());[cite: 1]`  
    `}`

    `@Test`  
    `void testAddPropertyNullContentThrowsException() {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `assertThrows(InvalidContentException.class, () -> file.addProperty(null));[cite: 1]`  
    `}`

    `@Test`  
    `void testAddPropertyWrongFileTypeThrowsException() {`  
        `File file = new File(FileType.IMAGE, dummyLocation);`  
        `char[] property = "KEY=VALUE".toCharArray();`  
        `assertThrows(WrongFileTypeException.class, () -> file.addProperty(property));[cite: 1]`  
    `}`

    `@Test`  
    `void testAddPropertyInvalidFormatThrowsException() {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `char[] invalidProperty = "KEYVALUE".toCharArray();`  
        `assertThrows(InvalidContentException.class, () -> file.addProperty(invalidProperty));[cite: 1]`  
    `}`

    `// --- Pruebas para addImageBytes ---`

    `@Test`  
    `void testAddImageBytesValid() throws Exception {`  
        `File file = new File(FileType.IMAGE, dummyLocation);`  
        `char[] imageBytes = new char[]{10, 20, 255};`  
        `file.addImageBytes(imageBytes);`  
        `assertEquals(3, file.getContent().size());[cite: 1]`  
    `}`

    `@Test`  
    `void testAddImageBytesNullContentThrowsException() {`  
        `File file = new File(FileType.IMAGE, dummyLocation);`  
        `assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));[cite: 1]`  
    `}`

    `@Test`  
    `void testAddImageBytesWrongFileTypeThrowsException() {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `char[] imageBytes = new char[]{10, 20};`  
        `assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(imageBytes));[cite: 1]`  
    `}`

    `@Test`  
    `void testAddImageBytesWrongEncodingThrowsException() {`  
        `File file = new File(FileType.IMAGE, dummyLocation);`  
        `char[] invalidBytes = new char[]{10, 300}; // 300 > 255`  
        `assertThrows(WrongEncodingException.class, () -> file.addImageBytes(invalidBytes));[cite: 1]`  
    `}`

    `// --- Pruebas para removeContent ---`

    `@Test`  
    `void testRemoveContentPartial() throws Exception {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `file.addProperty("KEY=VALUE".toCharArray());`  
        `file.removeContent(3);`  
        `assertEquals(6, file.getContent().size());[cite: 1]`  
    `}`

    `@Test`  
    `void testRemoveContentExceedingSizeEmptiesContentWithoutException() throws Exception {`  
        `File file = new File(FileType.PROPERTY, dummyLocation);`  
        `file.addProperty("KEY=VALUE".toCharArray());`  
        `assertDoesNotThrow(() -> file.removeContent(20));[cite: 1]`  
        `assertTrue(file.getContent().isEmpty());[cite: 1]`  
    `}`  
`}`

### **Paso 8: Registrar Conversación de Pruebas y Commit**

> 1. Guarda el historial de interacción correspondiente a las pruebas en un archivo denominado conv\_prueba.txt (o .md) en el directorio del proyecto.  
> 2. Agrega las pruebas y la conversación al control de versiones:  
>    `git add .`  
>    `git commit -m "test: add JUnit unit tests and test chat history"`

### **Paso 9: Subir los Cambios al Repositorio Forkeado**

Sube todos tus commits locales a GitHub:

`git push origin main`

### **Paso 10: Crear el Pull Request (PR)**

> 1. Dirígete a la página de tu repositorio forkeado en GitHub.  
> 2. Haz clic en la pestaña **Pull requests** y selecciona **New pull request**.  
> 3. Asegúrate de seleccionar el repositorio base original (GRISE-UPM/2026b-ESPE-parte-c1).  
> 4. Escribe en el título del Pull Request tus **Nombres y Apellidos**.  
> 5. Haz clic en **Create pull request** para finalizar el proceso.

---

*User prompt: Hazlo en base a mis clases: File.java: package es.upm.grise.file; import java.util.ArrayList; import es.upm.grise.file.exceptions.InvalidContentException; import es.upm.grise.file.exceptions.WrongEncodingException; import es.upm.grise.file.exceptions.WrongFileTypeException; public class File {     private ArrayList\<Character\> content;     private FileType type;     private Location location;     /\*      \* Method to code/test      \*/     public File(FileType type, Location location) {             }     /\*      \* Method to code/test      \*/     public void addProperty(char\[\] content) throws InvalidContentException, WrongFileTypeException {             }         /\*      \* Method to code/test      \*/     public void addImageBytes(char\[\] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {             }                   /\*      \* Method to code/test      \*/     public void removeContent(int numberChars) {             }         /\*      \* getters      \*/         public ArrayList\<Character\> getContent() {         return content;     }     public FileType getType() {         return type;     }     public Location getLocation() {         return location;     }     } package es.upm.grise.file; public enum FileType {     PROPERTY, IMAGE     } package es.upm.grise.file; public class FileUtils {     private static long result;         /\*      \* Useful for testing      \*/     public static void defineCRC(long result) {                 FileUtils.result \= result;             }         /\*      \* Implementation not needed      \*/     public static long calculateCRC32(byte\[\] bytes) {                 return result;             }     } package es.upm.grise.file; import java.nio.file.Path; public class Location {         Path location;         public Location(Path location) {                 this.location \= location;             }     public Path getLocation() {                 return location;             } } package es.upm.grise.file; import org.junit.jupiter.api.Test; class CruiseControlTest {     @Test     public void smokeTest() {}     } Usa esto desde el punto 5*

Response: I encountered an error doing what you asked. Could you try again?

---

