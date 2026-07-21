package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;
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

    // --- PRUEBAS PARA addProperty ---

    @Test
    public void testAddPropertySuccess() throws InvalidContentException, WrongFileTypeException {
        char[] content = "clave=valor".toCharArray();
        propertyFile.addProperty(content);
        assertEquals(11, propertyFile.getContent().size());
    }

    @Test
    public void testAddPropertyNullContentThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(null);
        });
    }

    @Test
    public void testAddPropertyWrongFileTypeThrowsException() {
        char[] content = "clave=valor".toCharArray();
        assertThrows(WrongFileTypeException.class, () -> {
            imageFile.addProperty(content);
        });
    }

    @Test
    public void testAddPropertyInvalidFormatThrowsException() {
        char[] content = "formatoInvalido".toCharArray();
        assertThrows(InvalidContentException.class, () -> {
            propertyFile.addProperty(content);
        });
    }

    // --- PRUEBAS PARA addImageBytes ---

    @Test
    public void testAddImageBytesSuccess() throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        char[] content = new char[]{10, 20, 30};
        imageFile.addImageBytes(content);
        assertEquals(3, imageFile.getContent().size());
    }

    @Test
    public void testAddImageBytesNullContentThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            imageFile.addImageBytes(null);
        });
    }

    @Test
    public void testAddImageBytesWrongFileTypeThrowsException() {
        char[] content = new char[]{10, 20};
        assertThrows(WrongFileTypeException.class, () -> {
            propertyFile.addImageBytes(content);
        });
    }

    @Test
    public void testAddImageBytesWrongEncodingThrowsException() {
        char[] content = new char[]{300}; // Mayor a 255
        assertThrows(WrongEncodingException.class, () -> {
            imageFile.addImageBytes(content);
        });
    }

    // --- PRUEBAS PARA removeContent ---

    @Test
    public void testRemoveContentPartial() throws InvalidContentException, WrongFileTypeException {
        char[] content = "clave=valor".toCharArray();
        propertyFile.addProperty(content);
        propertyFile.removeContent(3);
        assertEquals(8, propertyFile.getContent().size());
    }

    @Test
    public void testRemoveContentMoreThanSizeClearsAll() throws InvalidContentException, WrongFileTypeException {
        char[] content = "clave=valor".toCharArray();
        propertyFile.addProperty(content);
        propertyFile.removeContent(20);
        assertEquals(0, propertyFile.getContent().size());
    }
}