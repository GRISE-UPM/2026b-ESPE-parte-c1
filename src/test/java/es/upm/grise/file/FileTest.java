package es.upm.grise.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import es.upm.grise.file.exceptions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.nio.file.Paths;

class FileTest {

    private File propertyFile;
    private File imageFile;

    @BeforeEach
    void setUp() {
        propertyFile = new File(FileType.PROPERTY, new Location(Paths.get("")));
        imageFile = new File(FileType.IMAGE, new Location(Paths.get("")));
    }

    // --- addProperty Tests ---

    @Test
    void testAddProperty_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(null));
    }

    @Test
    void testAddProperty_WrongFileType_ThrowsWrongFileTypeException() {
        char[] content = "key=value".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> imageFile.addProperty(content));
    }

    @Test
    void testAddProperty_InvalidFormatNoEquals_ThrowsInvalidContentException() {
        char[] content = "keyvalue".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(content));
    }

    @Test
    void testAddProperty_InvalidFormatStartsWithEquals_ThrowsInvalidContentException() {
        char[] content = "=value".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(content));
    }

    @Test
    void testAddProperty_InvalidFormatEndsWithEquals_ThrowsInvalidContentException() {
        char[] content = "key=".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(content));
    }

    @Test
    void testAddProperty_ValidContent_AddsToContent() throws Exception {
        char[] content = "DATE=20250919".toCharArray();
        propertyFile.addProperty(content);
        
        ArrayList<Character> expected = new ArrayList<>();
        for (char c : content) {
            expected.add(c);
        }
        assertEquals(expected, propertyFile.getContent());
    }

    // --- addImageBytes Tests ---

    @Test
    void testAddImageBytes_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> imageFile.addImageBytes(null));
    }

    @Test
    void testAddImageBytes_WrongFileType_ThrowsWrongFileTypeException() {
        char[] content = {0, 1, 2, 3};
        assertThrows(WrongFileTypeException.class, () -> propertyFile.addImageBytes(content));
    }

    @Test
    void testAddImageBytes_WrongEncoding_ThrowsWrongEncodingException() {
        char[] content = {256, 100};
        assertThrows(WrongEncodingException.class, () -> imageFile.addImageBytes(content));
    }

    @Test
    void testAddImageBytes_ValidContent_AddsToContent() throws Exception {
        char[] content = {0, 100, 200, 255};
        imageFile.addImageBytes(content);
        
        ArrayList<Character> expected = new ArrayList<>();
        for (char c : content) {
            expected.add(c);
        }
        assertEquals(expected, imageFile.getContent());
    }

    // --- removeContent Tests ---

    @Test
    void testRemoveContent_NumberGreaterThanSize_ClearsContent() throws Exception {
        char[] content = "DATE=20250919".toCharArray();
        propertyFile.addProperty(content);
        
        propertyFile.removeContent(100);
        
        assertTrue(propertyFile.getContent().isEmpty());
    }

    @Test
    void testRemoveContent_NumberLessThanSize_RemovesCorrectAmount() throws Exception {
        char[] content = "DATE=20250919".toCharArray();
        propertyFile.addProperty(content);
        
        propertyFile.removeContent(8);
        
        ArrayList<Character> expected = new ArrayList<>();
        for (char c : "DATE=".toCharArray()) {
            expected.add(c);
        }
        assertEquals(expected, propertyFile.getContent());
    }
}