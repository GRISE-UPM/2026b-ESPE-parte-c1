Enlace de la conversación con el LLM (Gemini): [Conversacion](https://share.gemini.google/opPvmYD4pUvj)

Conversación completa copiada y pegada:
Historial de Conversación
Usuario
necesito que me ayudes a ejecutar las pruebas de unidad usando JUnit, esta es mi estructura del archivo, tu dime que comandos debo aplicar

este es mi FileTest si lo necesitas:

Java
package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

class FileTest {

    private File propertyFile;
    private File imageFile;
    private Location dummyLocation;

    @BeforeEach
    void setUp() {
        // Instanciamos Location pasándole un Path válido
        dummyLocation = new Location(Paths.get("test", "path"));
        
        propertyFile = new File(FileType.PROPERTY, dummyLocation);
        imageFile = new File(FileType.IMAGE, dummyLocation);
    }

    // --- Pruebas del Constructor ---

    @Test
    void testConstructor_Initialization() {
        assertNotNull(propertyFile.getContent());
        assertTrue(propertyFile.getContent().isEmpty());
        assertEquals(FileType.PROPERTY, propertyFile.getType());
        assertEquals(dummyLocation, propertyFile.getLocation());
    }

    // --- Pruebas de addProperty ---

    @Test
    void testAddProperty_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(null));
    }

    @Test
    void testAddProperty_WrongFileType_ThrowsWrongFileTypeException() {
        char[] propertyData = "KEY=VALUE".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> imageFile.addProperty(propertyData));
    }

    @Test
    void testAddProperty_InvalidFormatNoEquals_ThrowsInvalidContentException() {
        char[] invalidData = "KEYVALUE".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(invalidData));
    }

    @Test
    void testAddProperty_InvalidFormatEqualsAtStart_ThrowsInvalidContentException() {
        char[] invalidData = "=VALUE".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(invalidData));
    }

    @Test
    void testAddProperty_InvalidFormatEqualsAtEnd_ThrowsInvalidContentException() {
        char[] invalidData = "KEY=".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(invalidData));
    }

    @Test
    void testAddProperty_ValidFormat_AppendsContent() throws Exception {
        char[] propertyData = "DATE=20250919".toCharArray();
        propertyFile.addProperty(propertyData);

        assertEquals(propertyData.length, propertyFile.getContent().size());
        for (int i = 0; i < propertyData.length; i++) {
            assertEquals(propertyData[i], propertyFile.getContent().get(i));
        }
    }

    // --- Pruebas de addImageBytes ---

    @Test
    void testAddImageBytes_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> imageFile.addImageBytes(null));
    }

    @Test
    void testAddImageBytes_WrongFileType_ThrowsWrongFileTypeException() {
        char[] imageData = new char[] { 100, 200, 150 };
        assertThrows(WrongFileTypeException.class, () -> propertyFile.addImageBytes(imageData));
    }

    @Test
    void testAddImageBytes_InvalidEncoding_ThrowsWrongEncodingException() {
        char[] invalidData = new char[] { 100, 256, 50 }; // 256 > 255
        assertThrows(WrongEncodingException.class, () -> imageFile.addImageBytes(invalidData));
    }

    @Test
    void testAddImageBytes_ValidBytes_AppendsContent() throws Exception {
        char[] imageData = new char[] { 0, 127, 255 };
        imageFile.addImageBytes(imageData);

        assertEquals(imageData.length, imageFile.getContent().size());
        for (int i = 0; i < imageData.length; i++) {
            assertEquals(imageData[i], imageFile.getContent().get(i));
        }
    }

    // --- Pruebas de removeContent ---

    @Test
    void testRemoveContent_RemovesSpecifiedNumberOfChars() throws Exception {
        propertyFile.addProperty("KEY=VALUE".toCharArray()); // 9 caracteres
        propertyFile.removeContent(3); // Queda "KEY=VA" (6 caracteres)

        assertEquals(6, propertyFile.getContent().size());
    }

    @Test
    void testRemoveContent_NumberCharsGreaterThanSize_ClearsContentWithoutException() throws Exception {
        propertyFile.addProperty("KEY=VALUE".toCharArray()); // 9 caracteres
        assertDoesNotThrow(() -> propertyFile.removeContent(20));
        assertTrue(propertyFile.getContent().isEmpty());
    }
}
Asistente (Gemini)
Para ejecutar tus pruebas de unidad con JUnit 5, el comando a utilizar dependerá de si prefieres usar la terminal (gracias a que tienes un archivo pom.xml de Maven) o tu entorno de desarrollo (IDE).

Opción 1: Usando la Terminal con Maven (Recomendado)
Dado que la estructura de tu proyecto sigue la convención estándar de Maven (src/main/java, src/test/java y pom.xml en la raíz), solo necesitas abrir la terminal en la carpeta raíz del proyecto (2026b-ESPE-parte-c1) y ejecutar:

1. Ejecutar todas las pruebas del proyecto:
Bash
mvn test
2. Ejecutar únicamente la clase FileTest:
Bash
mvn test -Dtest=FileTest
3. Ejecutar un test específico (ej. testAddProperty_ValidFormat_AppendsContent):
Bash
mvn test -Dtest=FileTest#testAddProperty_ValidFormat_AppendsContent
Nota: Si no tienes Maven instalado globalmente en el sistema pero el proyecto incluye el wrapper de Maven, reemplaza mvn por ./mvnw en Linux/macOS o mvnw.cmd en Windows PowerShell/CMD.

Opción 2: Desde el IDE (VS Code / Eclipse / IntelliJ)
Si estás trabajando directamente sobre la interfaz de tu editor:

VS Code:

Abre el archivo FileTest.java.

Haz clic en el botón de Play / Run Test (un icono verde) que aparece justo arriba de la declaración class FileTest o al lado de cada método @Test.

Alternativamente, abre la pestaña Testing en el panel izquierdo (icono de un matraz de laboratorio) y presiona Run.

Eclipse / IntelliJ IDEA:

Haz clic derecho sobre FileTest.java en el explorador de archivos.

Selecciona Run As > JUnit Test (en Eclipse) o Run 'FileTest' (en IntelliJ).

Usuario
ya hice el mvn test

Plaintext
PS C:\Users\jdiaz\OneDrive - Servicat\Escritorio\Jonathan Personal\INVESTIGACION\2026b-ESPE-parte-c1> mvn test
[INFO] Scanning for projects...
[INFO] 
[INFO] ------------------< es.upm.grise.profundizacion:file >------------------
[INFO] Building file 0.0.1-SNAPSHOT
[INFO]    from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ file ---
[INFO] skip non existing resourceDirectory C:\Users\jdiaz\OneDrive - Servicat\Escritorio\Jonathan Personal\INVESTIGACION\2026b-ESPE-parte-c1\src\main\resources
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ file ---
[INFO] Recompiling the module because of added or removed source files.
[INFO] Compiling 7 source files with javac [debug release 17] to target\classes
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ file ---
[INFO] skip non existing resourceDirectory C:\Users\jdiaz\OneDrive - Servicat\Escritorio\Jonathan Personal\INVESTIGACION\2026b-ESPE-parte-c1\src\test\resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ file ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 1 source file with javac [debug release 17] to target\test-classes
[INFO] 
[INFO] --- surefire:3.3.0:test (default-test) @ file ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
Downloading from central: https://repo.maven.apache.org/maven2/org/junit/jupiter/junit-jupiter-engine/5.13.4/junit-jupiter-engine-5.13.4.pom
Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/jupiter/junit-jupiter-engine/5.13.4/junit-jupiter-engine-5.13.4.pom (3.2 kB at 2.3 kB/s)
Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.13.4/junit-platform-engine-1.13.4.pom
Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-engine/1.13.4/junit-platform-engine-1.13.4.pom (3.2 kB at 25 kB/s)
Downloading from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.13.4/junit-platform-launcher-1.13.4.pom
Downloaded from central: https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-launcher/1.13.4/junit-platform-launcher-1.13.4.pom (3.0 kB at 8.6 kB/s)
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running es.upm.grise.file.FileTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.210 s -- in es.upm.grise.file.FileTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  12.959 s
[INFO] Finished at: 2026-07-21T09:49:16-05:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\jdiaz\OneDrive - Servicat\Escritorio\Jonathan Personal\INVESTIGACION\2026b-ESPE-parte-c1> 
Asistente (Gemini)
¡Excelentes noticias! 🎉 Todo ha salido perfecto y a la primera.

Analizando el resultado de la consola:

Compilación: Maven compiló correctamente tus 7 archivos fuente principales y tu archivo de pruebas.

Resultados de la prueba (FileTest):

Pruebas ejecutadas: 13

Fallos (Failures): 0

Errores (Errors): 0

Omitidas (Skipped): 0

Tiempo de ejecución: 0.210 segundos.

Resultado global: BUILD SUCCESS

Tus 13 casos de prueba para validar la creación, las excepciones en los métodos addProperty y addImageBytes, y la manipulación de contenido pasaron exitosamente.

Comandos útiles para las siguientes etapas
Si necesitas continuar trabajando en la práctica, aquí tienes unos comandos rápidos que te serán de ayuda:

Si haces cambios en el código y quieres volver a probar rápidamente:

Bash
mvn test
Si quieres limpiar archivos compilados antiguos antes de probar:

Bash
mvn clean test
Si necesitas generar el reporte de cobertura (si tienes JaCoCo configurado en el pom.xml):

Bash
mvn test jacoco:report