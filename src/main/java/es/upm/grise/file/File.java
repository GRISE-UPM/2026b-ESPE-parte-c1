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
     * Constructor
     */
    public File(FileType type, Location location) {
        this.content = new ArrayList<>();
        this.type = type;
        this.location = location;
    }

    /*
     * Añade una propiedad con formato clave=valor.
     */
    public void addProperty(char[] content)
            throws InvalidContentException, WrongFileTypeException {

        // Primero se verifica si el contenido es nulo.
        if (content == null) {
            throw new InvalidContentException();
        }

        // Una propiedad solo puede añadirse a un archivo PROPERTY.
        if (type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        int cantidadIguales = 0;
        int posicionIgual = -1;

        /*
         * Se valida completamente el contenido antes de modificar
         * la lista del archivo.
         */
        for (int i = 0; i < content.length; i++) {
            if (content[i] == '=') {
                cantidadIguales++;
                posicionIgual = i;
            }
        }

        boolean formatoInvalido =
                cantidadIguales != 1
                || posicionIgual == 0
                || posicionIgual == content.length - 1;

        if (formatoInvalido) {
            throw new InvalidContentException();
        }

        // Solo se agrega después de superar todas las validaciones.
        for (char character : content) {
            this.content.add(character);
        }
    }

    /*
     * Añade una parte de una imagen PNG de 8 bits.
     */
    public void addImageBytes(char[] content)
            throws InvalidContentException,
            WrongFileTypeException,
            WrongEncodingException {

        // Primero se verifica si el contenido es nulo.
        if (content == null) {
            throw new InvalidContentException();
        }

        // Los bytes de imagen solo pueden añadirse a un archivo IMAGE.
        if (type == FileType.PROPERTY) {
            throw new WrongFileTypeException();
        }

        /*
         * Primero se valida todo el arreglo.
         * De esta forma no se agrega contenido parcialmente.
         */
        for (char character : content) {
            if (character > 255) {
                throw new WrongEncodingException();
            }
        }

        // Solo se agrega después de validar todo el arreglo.
        for (char character : content) {
            this.content.add(character);
        }
    }

    /*
     * Elimina los últimos numberChars caracteres.
     */
    public void removeContent(int numberChars) {

        // Para cero, negativos o contenido vacío no se hace nada.
        if (numberChars <= 0 || content.isEmpty()) {
            return;
        }

        /*
         * Si la cantidad es igual o superior al tamaño,
         * se vacía el contenido.
         */
        if (numberChars >= content.size()) {
            content.clear();
            return;
        }

        int initialPosition = content.size() - numberChars;

        content.subList(initialPosition, content.size()).clear();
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