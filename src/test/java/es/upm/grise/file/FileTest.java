package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private Location location;

    @BeforeEach
    void setUp() {
        location = new Location(java.nio.file.Path.of("test"));
    }

    // --- PRUEBAS DE INICIALIZACIÓN ---

    @Test
    void testInitContentIsNotNullAndEmpty() {
        File file = new File(FileType.PROPERTY, location);
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(location, file.getLocation());
    }

    // --- PRUEBAS DE addProperty ---

    @Test
    void testAddPropertySuccess() throws Exception {
        File file = new File(FileType.PROPERTY, location);
        file.addProperty("KEY=VALUE".toCharArray());
        assertEquals(9, file.getContent().size());
    }

    @Test
    void testAddPropertyNullThrowsException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(InvalidContentException.class, () -> file.addProperty(null));
    }

    @Test
    void testAddPropertyWrongFileTypeThrowsException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(WrongFileTypeException.class, () -> file.addProperty("KEY=VALUE".toCharArray()));
    }

    @Test
    void testAddPropertyInvalidFormatThrowsException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(InvalidContentException.class, () -> file.addProperty("INVALID_FORMAT".toCharArray()));
        assertThrows(InvalidContentException.class, () -> file.addProperty("=VALUE".toCharArray()));
        assertThrows(InvalidContentException.class, () -> file.addProperty("KEY=".toCharArray()));
    }

    // --- PRUEBAS DE addImageBytes ---

    @Test
    void testAddImageBytesSuccess() throws Exception {
        File file = new File(FileType.IMAGE, location);
        file.addImageBytes(new char[]{0, 100, 255});
        assertEquals(3, file.getContent().size());
    }

    @Test
    void testAddImageBytesNullThrowsException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));
    }

    @Test
    void testAddImageBytesWrongFileTypeThrowsException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(new char[]{10, 20}));
    }

    @Test
    void testAddImageBytesWrongEncodingThrowsException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(WrongEncodingException.class, () -> file.addImageBytes(new char[]{256}));
    }

    // --- PRUEBAS DE removeContent ---

    @Test
    void testRemoveContentPartial() throws Exception {
        File file = new File(FileType.PROPERTY, location);
        file.addProperty("A=1".toCharArray());
        file.removeContent(1);
        assertEquals(2, file.getContent().size());
    }

    @Test
    void testRemoveContentExceedingSizeClearsContentWithoutException() throws Exception {
        File file = new File(FileType.PROPERTY, location);
        file.addProperty("A=1".toCharArray());
        assertDoesNotThrow(() -> file.removeContent(10));
        assertTrue(file.getContent().isEmpty());
    }
}