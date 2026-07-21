package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.*;

public class FileTest {

    private Location dummyLocation;

    @BeforeEach
    void setUp() {
        dummyLocation = new Location(Path.of("test"));
    }

    @Test
    void testFileInitialization() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        assertNotNull(file.getContent(), "Content should not be null");
        assertTrue(file.getContent().isEmpty(), "Content should be empty initially");
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(dummyLocation, file.getLocation());
    }

    // --- Pruebas para addProperty ---

    @Test
    void testAddPropertyValid() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        char[] property = "KEY=VALUE".toCharArray();
        file.addProperty(property);
        assertEquals(9, file.getContent().size());
    }

    @Test
    void testAddPropertyNullContentThrowsException() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        assertThrows(InvalidContentException.class, () -> file.addProperty(null));
    }

    @Test
    void testAddPropertyWrongFileTypeThrowsException() {
        File file = new File(FileType.IMAGE, dummyLocation);
        char[] property = "KEY=VALUE".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> file.addProperty(property));
    }

    @Test
    void testAddPropertyInvalidFormatThrowsException() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        char[] invalidProperty = "KEYVALUE".toCharArray();
        assertThrows(InvalidContentException.class, () -> file.addProperty(invalidProperty));
    }

    // --- Pruebas para addImageBytes ---

    @Test
    void testAddImageBytesValid() throws Exception {
        File file = new File(FileType.IMAGE, dummyLocation);
        char[] imageBytes = new char[]{10, 20, 255};
        file.addImageBytes(imageBytes);
        assertEquals(3, file.getContent().size());
    }

    @Test
    void testAddImageBytesNullContentThrowsException() {
        File file = new File(FileType.IMAGE, dummyLocation);
        assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));
    }

    @Test
    void testAddImageBytesWrongFileTypeThrowsException() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        char[] imageBytes = new char[]{10, 20};
        assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(imageBytes));
    }

    @Test
    void testAddImageBytesWrongEncodingThrowsException() {
        File file = new File(FileType.IMAGE, dummyLocation);
        char[] invalidBytes = new char[]{10, 300};
        assertThrows(WrongEncodingException.class, () -> file.addImageBytes(invalidBytes));
    }

    // --- Pruebas para removeContent ---

    @Test
    void testRemoveContentPartial() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        file.addProperty("KEY=VALUE".toCharArray());
        file.removeContent(3);
        assertEquals(6, file.getContent().size());
    }

    @Test
    void testRemoveContentExceedingSizeEmptiesContentWithoutException() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        file.addProperty("KEY=VALUE".toCharArray());
        assertDoesNotThrow(() -> file.removeContent(20));
        assertTrue(file.getContent().isEmpty());
    }
}
