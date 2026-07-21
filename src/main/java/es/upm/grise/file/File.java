package es.upm.grise.file;

import java.util.ArrayList;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class File {
    private ArrayList<Character> content;
    private FileType type;
    private Location location;

    public File(FileType type, Location location) {
        this.content = new ArrayList<>(); // Vacío pero no null
        this.type = type;                 // Asignado al parámetro
        this.location = location;         // Asignado al parámetro
    }

    public ArrayList<Character> getContent() {
        return content;
    }

    public FileType getType() {
        return type;
    }

    public Location getLocation() {
        return location;
    }

    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
        // Validar si el contenido es null
        if (content == null) {
            throw new InvalidContentException("Content cannot be null");
        }

        // Validar el tipo de archivo
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException("Cannot add property to an IMAGE file");
        }

        // Validar formato clave=valor
        String strContent = new String(content);
        if (!strContent.contains("=") || strContent.indexOf('=') == 0 || strContent.indexOf('=') == strContent.length() - 1) {
            throw new InvalidContentException("Content does not follow key=value format");
        }

        // Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }
    }

    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        // Validar si el contenido es null
        if (content == null) {
            throw new InvalidContentException("Content cannot be null");
        }

        // Validar el tipo de archivo
        if (this.type == FileType.PROPERTY) {
            throw new WrongFileTypeException("Cannot add image bytes to a PROPERTY file");
        }

        // Validar que los caracteres estén en el rango [0, 255]
        for (char c : content) {
            if (c > 255) {
                throw new WrongEncodingException("Character value exceeds 255");
            }
        }

        // Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }
    }

    public void removeContent(int numberChars) {
        if (numberChars >= this.content.size()) {
            // Vaciar el contenido si numberChars es mayor o igual al tamaño actual
            this.content.clear();
        } else if (numberChars > 0) {
            // Eliminar los últimos numberChars
            for (int i = 0; i < numberChars; i++) {
                this.content.remove(this.content.size() - 1);
            }
        }
    }

    public long getCRC32() {
        // Método según diagrama UML
        return 0L;
    }

    public long getDiskSize() {
        // Método según diagrama UML
        return this.content.size();
    }
}