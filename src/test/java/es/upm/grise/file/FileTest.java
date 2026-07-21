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

    private Path dummyPath;
    private Location dummyLocation;

    @BeforeEach
    public void setUp() {
        // Inicializamos un Path y un Location genéricos para usar en las pruebas
        dummyPath = Paths.get("dummy/path.txt");
        dummyLocation = new Location(dummyPath);
    }

    // ---------------------------------------------------------
    // Pruebas para el Constructor y Getters
    // ---------------------------------------------------------
    @Test
    public void testConstructor_InitializesCorrectly() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        
        assertNotNull(file.getContent(), "La lista de contenido debe estar inicializada");
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(dummyLocation, file.getLocation());
        assertEquals(dummyPath, file.getLocation().getLocation(), "El Path dentro de Location debe coincidir");
    }

    // ---------------------------------------------------------
    // Pruebas para addProperty()
    // ---------------------------------------------------------
    @Test
    public void testAddProperty_ThrowsWrongFileTypeExceptionForImage() {
        File file = new File(FileType.IMAGE, dummyLocation);
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(new char[]{'k', '=', 'v'});
        }, "Debe lanzar WrongFileTypeException si el tipo es IMAGE");
    }

    @Test
    public void testAddProperty_ThrowsInvalidContentExceptionForNull() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        }, "Debe lanzar InvalidContentException si el contenido es nulo");
    }

    @Test
    public void testAddProperty_ThrowsInvalidContentExceptionForNoEquals() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(new char[]{'k', 'e', 'y', 'v', 'a', 'l'});
        }, "Debe lanzar InvalidContentException si el contenido no tiene el signo '='");
    }

    @Test
    public void testAddProperty_AddsContentSuccessfully() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        char[] content = {'k', 'e', 'y', '=', 'v', 'a', 'l'};
        file.addProperty(content);
        
        assertEquals(7, file.getContent().size(), "El tamaño del contenido debe ser 7");
        assertEquals('=', file.getContent().get(3), "El índice 3 debe contener el signo '='");
    }

    // ---------------------------------------------------------
    // Pruebas para addImageBytes()
    // ---------------------------------------------------------
    @Test
    public void testAddImageBytes_ThrowsWrongFileTypeExceptionForProperty() {
        File file = new File(FileType.PROPERTY, dummyLocation);
        assertThrows(WrongFileTypeException.class, () -> {
            file.addImageBytes(new char[]{'a', 'b'});
        }, "Debe lanzar WrongFileTypeException si el tipo es PROPERTY");
    }

    @Test
    public void testAddImageBytes_ThrowsInvalidContentExceptionForNull() {
        File file = new File(FileType.IMAGE, dummyLocation);
        assertThrows(InvalidContentException.class, () -> {
            file.addImageBytes(null);
        }, "Debe lanzar InvalidContentException si el contenido es nulo");
    }

    @Test
    public void testAddImageBytes_ThrowsWrongEncodingException() {
        File file = new File(FileType.IMAGE, dummyLocation);
        assertThrows(WrongEncodingException.class, () -> {
            // Pasamos un carácter con valor mayor a 255
            file.addImageBytes(new char[]{(char) 256}); 
        }, "Debe lanzar WrongEncodingException si un caracter excede el valor 255");
    }

    @Test
    public void testAddImageBytes_AddsContentSuccessfully() throws Exception {
        File file = new File(FileType.IMAGE, dummyLocation);
        char[] content = {10, 150, 255}; // Valores permitidos <= 255
        file.addImageBytes(content);
        
        assertEquals(3, file.getContent().size(), "El tamaño del contenido debe ser 3");
        assertEquals((char) 255, file.getContent().get(2), "El último carácter debe haberse agregado correctamente");
    }

    // ---------------------------------------------------------
    // Pruebas para removeContent()
    // ---------------------------------------------------------
    @Test
    public void testRemoveContent_ZeroOrNegative_DoesNothing() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        file.addProperty(new char[]{'a', '=', 'b'});
        
        file.removeContent(0);
        assertEquals(3, file.getContent().size(), "El contenido no debe cambiar si se pide borrar 0");
        
        file.removeContent(-1);
        assertEquals(3, file.getContent().size(), "El contenido no debe cambiar si se pide borrar negativo");
    }

    @Test
    public void testRemoveContent_MoreThanSize_ClearsList() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        file.addProperty(new char[]{'a', '=', 'b'});
        
        file.removeContent(10); // Mayor que el tamaño actual (3)
        assertTrue(file.getContent().isEmpty(), "La lista de contenido debe quedar vacía");
    }

    @Test
    public void testRemoveContent_ExactNumberRemovedFromEnd() throws Exception {
        File file = new File(FileType.PROPERTY, dummyLocation);
        file.addProperty(new char[]{'a', '=', 'b'});
        
        file.removeContent(1); // Se debe remover el último caracter ('b')
        assertEquals(2, file.getContent().size(), "El tamaño del contenido debe ser 2");
        assertEquals('=', file.getContent().get(1), "El último caracter ahora debe ser '='");
    }
}