package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private File file;
    private FileType validFileType;
    private Location validLocation;

    @BeforeEach
    public void setUp() throws WrongFileTypeException {
        // Se obtienen valores válidos para las enumeraciones/tipos del proyecto
        validFileType = FileType.values()[0];
        validLocation = Location.values()[0];
        file = new File("test.txt", validFileType, validLocation);
    }

    @Test
    public void testConstructorValid() {
        assertEquals("test.txt", file.getName());
        assertEquals(validFileType, file.getType());
        assertEquals(validLocation, file.getLocation());
        assertNull(file.getContent());
    }

    @Test
    public void testConstructorNullNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new File(null, validFileType, validLocation);
        });
    }

    @Test
    public void testConstructorEmptyNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new File("   ", validFileType, validLocation);
        });
    }

    @Test
    public void testConstructorNullTypeThrowsException() {
        assertThrows(WrongFileTypeException.class, () -> {
            new File("test.txt", null, validLocation);
        });
    }

    @Test
    public void testConstructorNullLocationThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new File("test.txt", validFileType, null);
        });
    }

    @Test
    public void testSetNameValid() {
        file.setName("nuevo_nombre.pdf");
        assertEquals("nuevo_nombre.pdf", file.getName());
    }

    @Test
    public void testSetNameInvalidThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            file.setName("");
        });
    }

    @Test
    public void testSetFileTypeValid() throws WrongFileTypeException {
        file.setFileType(validFileType);
        assertEquals(validFileType, file.getType());
    }

    @Test
    public void testSetFileTypeNullThrowsException() {
        assertThrows(WrongFileTypeException.class, () -> {
            file.setFileType(null);
        });
    }

    @Test
    public void testSetLocationValid() {
        file.setLocation(validLocation);
        assertEquals(validLocation, file.getLocation());
    }

    @Test
    public void testSetLocationNullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            file.setLocation(null);
        });
    }

    @Test
    public void testSetContentValid() throws InvalidContentException {
        byte[] data = "Hola Mundo".getBytes();
        file.setContent(data);
        assertArrayEquals(data, file.getContent());
    }

    @Test
    public void testSetContentNullThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            file.setContent(null);
        });
    }

    @Test
    public void testSetContentEmptyThrowsException() {
        assertThrows(InvalidContentException.class, () -> {
            file.setContent(new byte[0]);
        });
    }

    @Test
    public void testSetBase64ContentAndGetBase64ContentValid() throws InvalidContentException, WrongEncodingException {
        String base64Input = "SG9sYSBNdW5kbw=="; // "Hola Mundo" en Base64
        file.setBase64Content(base64Input);
        
        assertEquals(base64Input, file.getBase64Content());
        assertEquals("Hola Mundo", new String(file.getContent()));
    }

    @Test
    public void testGetBase64ContentWhenNullContent() {
        assertNull(file.getBase64Content());
    }

    @Test
    public void testSetBase64ContentNullThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> {
            file.setBase64Content(null);
        });
    }

    @Test
    public void testSetBase64ContentEmptyThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> {
            file.setBase64Content("   ");
        });
    }

    @Test
    public void testSetBase64ContentInvalidEncodingThrowsWrongEncodingException() {
        assertThrows(WrongEncodingException.class, () -> {
            file.setBase64Content("TextoNoBase64Valid!@#$");
        });
    }
}