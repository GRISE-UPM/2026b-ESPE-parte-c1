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