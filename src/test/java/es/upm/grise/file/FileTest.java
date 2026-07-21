package es.upm.grise.file;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Paths;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private File propertyFile;
    private File imageFile;
    private Location location;

    @BeforeEach
    public void setUp() {
        location = new Location(Paths.get("/test/path"));
        propertyFile = new File(FileType.PROPERTY, location);
        imageFile = new File(FileType.IMAGE, location);
    }

    @Test
    public void testFileInitialization() {
        assertNotNull(propertyFile.getContent());
        assertTrue(propertyFile.getContent().isEmpty());
        assertEquals(FileType.PROPERTY, propertyFile.getType());
        assertEquals(location, propertyFile.getLocation());
    }

    @Test
    public void testAddPropertySuccess() throws Exception {
        char[] validProperty = "KEY=VALUE".toCharArray();
        propertyFile.addProperty(validProperty);
        assertEquals(9, propertyFile.getContent().size());
    }

    @Test
    public void testAddPropertyNullContentThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(null);
        });
    }

    @Test
    public void testAddPropertyWrongFileTypeThrowsException() {
        char[] validProperty = "KEY=VALUE".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> {
            imageFile.addProperty(validProperty);
        });
    }

    @Test
    public void testAddPropertyInvalidFormatThrowsException() {
        char[] invalidProperty = "INVALID_FORMAT".toCharArray();
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(invalidProperty);
        });
    }

    @Test
    public void testAddImageBytesSuccess() throws Exception {
        char[] validBytes = new char[]{10, 20, 30, 255};
        imageFile.addImageBytes(validBytes);
        assertEquals(4, imageFile.getContent().size());
    }

    @Test
    public void testAddImageBytesNullContentThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            imageFile.addImageBytes(null);
        });
    }

    @Test
    public void testAddImageBytesWrongFileTypeThrowsException() {
        char[] validBytes = new char[]{10, 20};
        assertThrows(WrongFileTypeException.class, () -> {
            propertyFile.addImageBytes(validBytes);
        });
    }

    @Test
    public void testAddImageBytesWrongEncodingThrowsException() {
        char[] invalidBytes = new char[]{10, 300};
        assertThrows(WrongEncodingException.class, () -> {
            imageFile.addImageBytes(invalidBytes);
        });
    }

    @Test
    public void testRemoveContentPartial() throws Exception {
        char[] validProperty = "KEY=VALUE".toCharArray();
        propertyFile.addProperty(validProperty);
        propertyFile.removeContent(3);
        assertEquals(6, propertyFile.getContent().size());
    }

    @Test
    public void testRemoveContentExceedingLength() throws Exception {
        char[] validProperty = "KEY=VALUE".toCharArray();
        propertyFile.addProperty(validProperty);
        propertyFile.removeContent(50);
        assertTrue(propertyFile.getContent().isEmpty());
    }
}