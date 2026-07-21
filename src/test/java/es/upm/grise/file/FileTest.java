package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private File propertyFile;
    private File imageFile;

    @BeforeEach
    public void setUp() {
        // Inicialización de instancias para las pruebas
        propertyFile = new File(FileType.PROPERTY, new Location(null));
        imageFile = new File(FileType.IMAGE, new Location(null));
    }

    // ==========================================
    // PRUEBAS DE INICIALIZACIÓN / CONSTRUCTOR
    // ==========================================

    @Test
    @DisplayName("El constructor debe inicializar el contenido vacío no nulo, tipo y ubicación")
    public void testConstructor() {
        Location location = new Location(null);
        File file = new File(FileType.PROPERTY, location);

        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(location, file.getLocation());
    }

    // ==========================================
    // PRUEBAS DE addProperty
    // ==========================================

    @Test
    @DisplayName("addProperty lanza InvalidContentException cuando el contenido es null")
    public void testAddPropertyNullContent() {
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(null);
        });
    }

    @Test
    @DisplayName("addProperty lanza WrongFileTypeException cuando el tipo de archivo es IMAGE")
    public void testAddPropertyWrongFileType() {
        char[] validProperty = "key=value".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> {
            imageFile.addProperty(validProperty);
        });
    }

    @Test
    @DisplayName("addProperty lanza InvalidContentException si el contenido no contiene '='")
    public void testAddPropertyWithoutEqualsSign() {
        char[] invalidProperty = "keyvalue".toCharArray();
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(invalidProperty);
        });
    }

    @Test
    @DisplayName("addProperty lanza InvalidContentException si empieza con '='")
    public void testAddPropertyStartsWithEqualsSign() {
        char[] invalidProperty = "=value".toCharArray();
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(invalidProperty);
        });
    }

    @Test
    @DisplayName("addProperty lanza InvalidContentException si termina con '='")
    public void testAddPropertyEndsWithEqualsSign() {
        char[] invalidProperty = "key=".toCharArray();
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(invalidProperty);
        });
    }

    @Test
    @DisplayName("addProperty añade el contenido correctamente")
    public void testAddPropertySuccess() throws InvalidContentException, WrongFileTypeException {
        char[] property = "key=value".toCharArray();
        propertyFile.addProperty(property);

        assertEquals(9, propertyFile.getContent().size());
        
        StringBuilder sb = new StringBuilder();
        for (char c : propertyFile.getContent()) {
            sb.append(c);
        }
        assertEquals("key=value", sb.toString());
    }

    // ==========================================
    // PRUEBAS DE addImageBytes
    // ==========================================

    @Test
    @DisplayName("addImageBytes lanza InvalidContentException cuando el contenido es null")
    public void testAddImageBytesNullContent() {
        assertThrows(InvalidContentException.class, () -> {
            imageFile.addImageBytes(null);
        });
    }

    @Test
    @DisplayName("addImageBytes lanza WrongFileTypeException cuando el tipo de archivo es PROPERTY")
    public void testAddImageBytesWrongFileType() {
        char[] bytes = {65, 66, 67};
        assertThrows(WrongFileTypeException.class, () -> {
            propertyFile.addImageBytes(bytes);
        });
    }

    @Test
    @DisplayName("addImageBytes lanza WrongEncodingException si contiene caracteres con código ASCII mayor a 255")
    public void testAddImageBytesWrongEncoding() {
        char[] invalidBytes = {100, 256, 120};
        assertThrows(WrongEncodingException.class, () -> {
            imageFile.addImageBytes(invalidBytes);
        });
    }

    @Test
    @DisplayName("addImageBytes añade los bytes de imagen correctamente")
    public void testAddImageBytesSuccess() throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        char[] bytes = {0, 128, 255};
        imageFile.addImageBytes(bytes);

        assertEquals(3, imageFile.getContent().size());
        assertEquals((char) 0, imageFile.getContent().get(0));
        assertEquals((char) 128, imageFile.getContent().get(1));
        assertEquals((char) 255, imageFile.getContent().get(2));
    }

    // ==========================================
    // PRUEBAS DE removeContent
    // ==========================================

    @Test
    @DisplayName("removeContent no modifica el contenido si numberChars es <= 0")
    public void testRemoveContentZeroOrNegative() throws InvalidContentException, WrongFileTypeException {
        propertyFile.addProperty("key=value".toCharArray());
        int initialSize = propertyFile.getContent().size();

        propertyFile.removeContent(0);
        assertEquals(initialSize, propertyFile.getContent().size());

        propertyFile.removeContent(-5);
        assertEquals(initialSize, propertyFile.getContent().size());
    }

    @Test
    @DisplayName("removeContent vacía todo el contenido si numberChars es mayor o igual al tamaño actual")
    public void testRemoveContentGreaterOrEqualThanSize() throws InvalidContentException, WrongFileTypeException {
        propertyFile.addProperty("a=b".toCharArray()); // Tamaño: 3

        propertyFile.removeContent(3);
        assertTrue(propertyFile.getContent().isEmpty());

        propertyFile.addProperty("x=y".toCharArray()); // Tamaño: 3
        propertyFile.removeContent(10);
        assertTrue(propertyFile.getContent().isEmpty());
    }

    @Test
    @DisplayName("removeContent elimina únicamente los últimos N caracteres solicitados")
    public void testRemoveContentPartial() throws InvalidContentException, WrongFileTypeException {
        propertyFile.addProperty("abc=def".toCharArray()); // "abc=def" (7 chars)
        propertyFile.removeContent(3); // Elimina "def"

        assertEquals(4, propertyFile.getContent().size());

        StringBuilder sb = new StringBuilder();
        for (char c : propertyFile.getContent()) {
            sb.append(c);
        }
        assertEquals("abc=", sb.toString());
    }
}