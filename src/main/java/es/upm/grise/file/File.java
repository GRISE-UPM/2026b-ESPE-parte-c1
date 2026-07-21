package es.upm.grise.file;

import java.util.ArrayList;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class File {

    private ArrayList<Character> content;
    private FileType type;
    private Location location;

    /*
     * Constructor de la clase File
     */
    public File(FileType type, Location location) {
        this.type = type;
        this.location = location;
        this.content = new ArrayList<>(); // Inicializado vacío pero no null
    }

    /*
     * Añade un par clave=valor al contenido existente.
     */
    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
        // 1. Validar si content es null
        if (content == null) {
            throw new InvalidContentException();
        }

        // 2. Validar que el tipo de archivo no sea IMAGE
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        // 3. Validar el formato clave=valor (debe contener '=' y no estar al inicio ni al final)
        String contentStr = new String(content);
        int equalsIndex = contentStr.indexOf('=');
        if (equalsIndex <= 0 || equalsIndex == contentStr.length() - 1) {
            throw new InvalidContentException();
        }

        // 4. Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }
    }

    /*
     * Añade bytes de imagen PNG al contenido existente.
     */
    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        // 1. Validar si content es null
        if (content == null) {
            throw new InvalidContentException();
        }

        // 2. Validar que el tipo de archivo no sea PROPERTY
        if (this.type == FileType.PROPERTY) {
            throw new WrongFileTypeException();
        }

        // 3. Validar que ningún carácter sea mayor que 255 (UTF-8 / 8 bits)
        for (char c : content) {
            if (c > 255) {
                throw new WrongEncodingException();
            }
        }

        // 4. Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }
    }

    /*
     * Elimina los últimos numberChars caracteres del contenido.
     */
    public void removeContent(int numberChars) {
        if (numberChars <= 0) {
            return;
        }

        // Si numberChars es mayor o igual a la cantidad actual, vaciar la lista
        if (numberChars >= this.content.size()) {
            this.content.clear();
        } else {
            // Eliminar desde el final
            for (int i = 0; i < numberChars; i++) {
                this.content.remove(this.content.size() - 1);
            }
        }
    }

    /*
     * Métodos del diagrama UML: getCRC32() y getDiskSize()
     */
    public long getCRC32() {
        byte[] bytes = new byte[this.content.size()];
        for (int i = 0; i < this.content.size(); i++) {
            bytes[i] = (byte) (char) this.content.get(i);
        }
        return FileUtils.calculateCRC32(bytes);
    }

    public long getDiskSize() {
        return this.content.size();
    }

    /*
     * Getters
     */
    public ArrayList<Character> getContent() {
        return content;
    }

    public FileType getType() {
        return type;
    }

    public Location getLocation() {
        return location;
    }
}