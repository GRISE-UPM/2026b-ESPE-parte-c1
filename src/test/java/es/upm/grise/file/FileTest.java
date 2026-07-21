package es.upm.grise.file;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileTest {

    // ==========================================
    // Tests del Constructor
    // ==========================================

    @Test
    public void testConstructor_InitializesCorrectly() {
        Location location = new Location(Path.of("ruta"));
        File file = new File(FileType.PROPERTY, location);

        assertNotNull(file.getContent(), "El content no debe ser null");
        assertTrue(file.getContent().isEmpty(), "El content debe estar vacío al inicializar");
        assertEquals(FileType.PROPERTY, file.getType(), "El type debe guardarse correctamente");
        assertEquals(location, file.getLocation(), "El location debe guardarse correctamente");
    }

    // ==========================================
    // Tests de addProperty
    // ==========================================

    @Test
    public void testAddProperty_CorrectCase_AddsToContent() {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        char[] content = "clave=valor".toCharArray();

        assertDoesNotThrow(() -> file.addProperty(content), "No debe lanzar excepción para un contenido válido");
        assertEquals(11, file.getContent().size(), "El tamaño del contenido debe ser 11");
        assertEquals('c', file.getContent().get(0), "El primer carácter debe coincidir");
    }

    @Test
    public void testAddProperty_NullContent_ThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));

        assertThrows(InvalidContentException.class, () -> file.addProperty(null));
    }

    @Test
    public void testAddProperty_TypeImage_ThrowsWrongFileTypeException() {
        // Se inicializa con tipo IMAGE
        File file = new File(FileType.IMAGE, new Location(Path.of("ruta")));
        char[] content = "clave=valor".toCharArray();

        assertThrows(WrongFileTypeException.class, () -> file.addProperty(content));
    }

    @Test
    public void testAddProperty_MissingEquals_ThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        char[] content = "clave_valor".toCharArray(); // Sin el símbolo '='

        assertThrows(InvalidContentException.class, () -> file.addProperty(content));
    }

    @Test
    public void testAddProperty_EmptyKey_ThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        char[] content = "=valor".toCharArray(); // Clave vacía

        assertThrows(InvalidContentException.class, () -> file.addProperty(content));
    }

    @Test
    public void testAddProperty_EmptyValue_ThrowsInvalidContentException() {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        char[] content = "clave=".toCharArray(); // Valor vacío

        assertThrows(InvalidContentException.class, () -> file.addProperty(content));
    }

    // ==========================================
    // Tests de addImageBytes
    // ==========================================

    @Test
    public void testAddImageBytes_CorrectCase_AddsToContent() {
        File file = new File(FileType.IMAGE, new Location(Path.of("ruta")));
        char[] content = new char[]{10, 50, 100, 255};

        assertDoesNotThrow(() -> file.addImageBytes(content), "No debe lanzar excepción con bytes correctos");
        assertEquals(4, file.getContent().size(), "Debe añadir 4 elementos al contenido");
        assertEquals((char) 255, file.getContent().get(3));
    }

    @Test
    public void testAddImageBytes_NullContent_ThrowsInvalidContentException() {
        File file = new File(FileType.IMAGE, new Location(Path.of("ruta")));

        assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));
    }

    @Test
    public void testAddImageBytes_TypeProperty_ThrowsWrongFileTypeException() {
        // Se inicializa con tipo PROPERTY
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        char[] content = new char[]{10, 50, 100};

        assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(content));
    }

    @Test
    public void testAddImageBytes_CharGreaterThan255_ThrowsWrongEncodingException() {
        File file = new File(FileType.IMAGE, new Location(Path.of("ruta")));
        char[] content = new char[]{10, 50, 256, 100}; // 256 excede el máximo permitido

        assertThrows(WrongEncodingException.class, () -> file.addImageBytes(content));
    }

    // ==========================================
    // Tests de removeContent
    // ==========================================

    @Test
    public void testRemoveContent_RemovesLastNChars() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        file.addProperty("clave=valor".toCharArray()); // 11 caracteres en total
        
        // Eliminamos los últimos 5 ("valor")
        file.removeContent(5);

        assertEquals(6, file.getContent().size(), "El tamaño restante debe ser 6");
        assertEquals('=', file.getContent().get(5), "El último carácter debe ser '='");
    }

    @Test
    public void testRemoveContent_ExceedsSize_ClearsWithoutException() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        file.addProperty("a=b".toCharArray()); // 3 caracteres

        // Pedimos eliminar más caracteres de los que existen (10 > 3)
        assertDoesNotThrow(() -> file.removeContent(10), "No debe lanzar excepción si N supera el tamaño");
        assertTrue(file.getContent().isEmpty(), "El contenido debe quedar vacío");
    }

    @Test
    public void testRemoveContent_ZeroOrNegative_DoesNothing() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Path.of("ruta")));
        file.addProperty("a=b".toCharArray());

        file.removeContent(0);
        assertEquals(3, file.getContent().size(), "No debe borrar nada si se pasa 0");

        file.removeContent(-2);
        assertEquals(3, file.getContent().size(), "No debe borrar nada si se pasa negativo");
    }
}