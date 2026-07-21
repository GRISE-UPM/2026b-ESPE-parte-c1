package es.upm.grise.file;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.nio.file.Paths;

import es.upm.grise.file.exceptions.*;

public class FileTest {

    @Test
    public void testFileConstructorInitializesCorrectly() {
        Location location = new Location(Paths.get("test.txt"));
        File file = new File(FileType.PROPERTY, location);
        
        assertEquals(FileType.PROPERTY, file.getType());
        assertEquals(location, file.getLocation());
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
    }

    @Test
    public void testAddProperty_ThrowsInvalidContentException_WhenContentIsNull() {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    @Test
    public void testAddProperty_ThrowsWrongFileTypeException_WhenTypeIsImage() {
        File file = new File(FileType.IMAGE, new Location(Paths.get("test.png")));
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty("key=value".toCharArray());
        });
    }

    @Test
    public void testAddProperty_ThrowsInvalidContentException_WhenNoEqualsSign() {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty("keyvalue".toCharArray());
        });
    }

    @Test
    public void testAddProperty_Success() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        file.addProperty("key=value".toCharArray());
        assertEquals(9, file.getContent().size());
        assertEquals('k', file.getContent().get(0));
    }

    @Test
    public void testAddImageBytes_ThrowsInvalidContentException_WhenContentIsNull() {
        File file = new File(FileType.IMAGE, new Location(Paths.get("test.png")));
        assertThrows(InvalidContentException.class, () -> {
            file.addImageBytes(null);
        });
    }

    @Test
    public void testAddImageBytes_ThrowsWrongFileTypeException_WhenTypeIsProperty() {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        assertThrows(WrongFileTypeException.class, () -> {
            file.addImageBytes(new char[]{ 10, 20 });
        });
    }

    @Test
    public void testAddImageBytes_ThrowsWrongEncodingException_WhenCharGreaterThan255() {
        File file = new File(FileType.IMAGE, new Location(Paths.get("test.png")));
        assertThrows(WrongEncodingException.class, () -> {
            file.addImageBytes(new char[]{ 256, 10 });
        });
    }

    @Test
    public void testAddImageBytes_Success() throws Exception {
        File file = new File(FileType.IMAGE, new Location(Paths.get("test.png")));
        file.addImageBytes(new char[]{ 10, 200, 255 });
        assertEquals(3, file.getContent().size());
        assertEquals(10, (char) file.getContent().get(0));
    }

    @Test
    public void testRemoveContent_RemovesCorrectAmount() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        file.addProperty("key=value".toCharArray());
        file.removeContent(5);
        assertEquals(4, file.getContent().size());
    }

    @Test
    public void testRemoveContent_ClearsList_WhenRemovingMoreThanSize() throws Exception {
        File file = new File(FileType.PROPERTY, new Location(Paths.get("test.txt")));
        file.addProperty("key=value".toCharArray());
        file.removeContent(100);
        assertTrue(file.getContent().isEmpty());
    }
}