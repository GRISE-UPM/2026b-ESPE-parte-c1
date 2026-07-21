package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class FileTest {

    private Location location;

    @BeforeEach
    public void setUp() {
        location = new Location(Path.of("prueba.txt"));
    }


    @Test
    public void testConstructor() {

        File file = new File(FileType.PROPERTY, location);

        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(location, file.getLocation());
    }


    @Test
    public void testAddPropertyCorrecto()
            throws InvalidContentException, WrongFileTypeException {

        File file = new File(FileType.PROPERTY, location);

        file.addProperty("nombre=Juan".toCharArray());

        assertEquals(11, file.getContent().size());
        assertEquals('n', file.getContent().get(0));
    }


    @Test
    public void testAddPropertyContenidoIncorrecto() {

        File file = new File(FileType.PROPERTY, location);

        assertThrows(
            InvalidContentException.class,
            () -> file.addProperty("nombre".toCharArray())
        );
    }


    @Test
    public void testAddPropertyTipoIncorrecto() {

        File file = new File(FileType.IMAGE, location);

        assertThrows(
            WrongFileTypeException.class,
            () -> file.addProperty("nombre=Juan".toCharArray())
        );
    }


    @Test
    public void testAddImageBytesCorrecto()
            throws InvalidContentException,
            WrongFileTypeException,
            WrongEncodingException {

        File file = new File(FileType.IMAGE, location);

        char[] bytes = {(char)0, (char)100, (char)255};

        file.addImageBytes(bytes);

        assertEquals(3, file.getContent().size());
    }


    @Test
    public void testAddImageBytesEncodingIncorrecto() {

        File file = new File(FileType.IMAGE, location);

        char[] bytes = {(char)256};

        assertThrows(
            WrongEncodingException.class,
            () -> file.addImageBytes(bytes)
        );
    }


    @Test
    public void testAddImageBytesTipoIncorrecto() {

        File file = new File(FileType.PROPERTY, location);

        char[] bytes = {(char)20};

        assertThrows(
            WrongFileTypeException.class,
            () -> file.addImageBytes(bytes)
        );
    }


    @Test
    public void testRemoveContent()
            throws InvalidContentException,
            WrongFileTypeException {

        File file = new File(FileType.PROPERTY, location);

        file.addProperty("A=B".toCharArray());

        file.removeContent(2);

        assertEquals(1, file.getContent().size());
        assertEquals('A', file.getContent().get(0));
    }

}