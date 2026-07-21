package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private File propertyFile;
    private File imageFile;

    @BeforeEach
    public void setUp() {
        propertyFile = new File(FileType.PROPERTY, null);
        imageFile = new File(FileType.IMAGE, null);
    }

    @Test
    public void testConstructorInitializesEmptyContent() {
        assertNotNull(propertyFile.getContent());
        assertTrue(propertyFile.getContent().isEmpty());
    }

    @Test
    public void testAddPropertySuccess() throws Exception {
        char[] validProperty = "clave=valor".toCharArray();
        propertyFile.addProperty(validProperty);
        assertEquals(11, propertyFile.getContent().size());
    }

    @Test
    public void testAddPropertyNullContentThrowsException() {
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(null));
    }

    @Test
    public void testAddPropertyWrongFileTypeThrowsException() {
        char[] validProperty = "clave=valor".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> imageFile.addProperty(validProperty));
    }

    @Test
    public void testAddPropertyInvalidFormatThrowsException() {
        char[] invalidProperty = "sinIgual".toCharArray();
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(invalidProperty));
    }

    @Test
    public void testAddImageBytesSuccess() throws Exception {
        char[] validBytes = new char[]{100, 200, 250};
        imageFile.addImageBytes(validBytes);
        assertEquals(3, imageFile.getContent().size());
    }

    @Test
    public void testAddImageBytesNullThrowsException() {
        assertThrows(InvalidContentException.class, () -> imageFile.addImageBytes(null));
    }

    @Test
    public void testAddImageBytesWrongFileTypeThrowsException() {
        char[] validBytes = new char[]{100, 200};
        assertThrows(WrongFileTypeException.class, () -> propertyFile.addImageBytes(validBytes));
    }

    @Test
    public void testAddImageBytesWrongEncodingThrowsException() {
        char[] invalidEncodingBytes = new char[]{100, 300};
        assertThrows(WrongEncodingException.class, () -> imageFile.addImageBytes(invalidEncodingBytes));
    }

    @Test
    public void testRemoveContentPartial() throws Exception {
        char[] validProperty = "clave=valor".toCharArray();
        propertyFile.addProperty(validProperty);
        propertyFile.removeContent(5);
        assertEquals(6, propertyFile.getContent().size());
    }

    @Test
    public void testRemoveContentExceedsSizeClearsContent() throws Exception {
        char[] validProperty = "clave=valor".toCharArray();
        propertyFile.addProperty(validProperty);
        assertDoesNotThrow(() -> propertyFile.removeContent(50));
        assertEquals(0, propertyFile.getContent().size());
    }
}