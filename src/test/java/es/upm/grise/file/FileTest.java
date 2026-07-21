package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private Location location;

    @BeforeEach
    public void setup() {
        location = new Location(java.nio.file.Path.of("test/path"));
    }

    @Test
    public void testInitialization() {
        File file = new File(FileType.PROPERTY, location);
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(location, file.getLocation());
        assertTrue(file.getContent().isEmpty());
    }

    // --- Tests for addProperty ---

    @Test
    public void testAddPropertyNullContentThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    @Test
    public void testAddPropertyWrongFileTypeThrowsWrongFileTypeException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty("key=value".toCharArray());
        });
    }

    @Test
    public void testAddPropertyInvalidFormatThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty("keyvalue".toCharArray()); // no '=' sign
        });
    }

    @Test
    public void testAddPropertyValidFormatSuccess() {
        File file = new File(FileType.PROPERTY, location);
        assertDoesNotThrow(() -> {
            file.addProperty("key=value".toCharArray());
        });
        assertEquals(9, file.getContent().size());
        assertEquals('k', file.getContent().get(0));
    }

    // --- Tests for addImageBytes ---

    @Test
    public void testAddImageBytesNullContentThrowsInvalidContentException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(InvalidContentException.class, () -> {
            file.addImageBytes(null);
        });
    }

    @Test
    public void testAddImageBytesWrongFileTypeThrowsWrongFileTypeException() {
        File file = new File(FileType.PROPERTY, location);
        assertThrows(WrongFileTypeException.class, () -> {
            file.addImageBytes(new char[] { 100, 200 });
        });
    }

    @Test
    public void testAddImageBytesWrongEncodingThrowsWrongEncodingException() {
        File file = new File(FileType.IMAGE, location);
        assertThrows(WrongEncodingException.class, () -> {
            file.addImageBytes(new char[] { 256 }); // char > 255
        });
    }

    @Test
    public void testAddImageBytesValidEncodingSuccess() {
        File file = new File(FileType.IMAGE, location);
        assertDoesNotThrow(() -> {
            file.addImageBytes(new char[] { 255, 0, 128 });
        });
        assertEquals(3, file.getContent().size());
        assertEquals((char)255, file.getContent().get(0));
    }

    // --- Tests for removeContent ---

    @Test
    public void testRemoveContentNumberCharsGreaterThanSize() throws Exception {
        File file = new File(FileType.PROPERTY, location);
        file.addProperty("key=value".toCharArray()); // 9 chars
        
        file.removeContent(10); // > 9
        
        assertTrue(file.getContent().isEmpty());
    }

    @Test
    public void testRemoveContentNumberCharsLessThanSize() throws Exception {
        File file = new File(FileType.PROPERTY, location);
        file.addProperty("key=value".toCharArray()); // 9 chars
        
        file.removeContent(5); // remove "=value", remaining "key"
        
        assertEquals(4, file.getContent().size());
        assertEquals('k', file.getContent().get(0));
        assertEquals('e', file.getContent().get(1));
        assertEquals('y', file.getContent().get(2));
        assertEquals('=', file.getContent().get(3));
    }
}