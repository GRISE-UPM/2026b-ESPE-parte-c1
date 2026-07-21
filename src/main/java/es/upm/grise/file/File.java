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
     * Method to code/test
     */
    public File(FileType type, Location location) {
        // Inicialización: content debe estar vacío pero no ser null
        this.content = new ArrayList<>();
        // El file type y location deben asignarse a los parámetros recibidos[cite: 2]
        this.type = type;
        this.location = location;
    }

    /*
     * Method to code/test
     */
    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
        // 1. Si el content es null, se debe lanzar InvalidContentException[cite: 2]
        if (content == null) {
            throw new InvalidContentException();
        }

        // 2. Si el file type es IMAGE, se debe lanzar WrongFileTypeException[cite: 2]
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        // 3. Validar que content siga el formato clave=valor (debe incluir '=' y no estar vacío a los lados)
        String strContent = new String(content);
        if (!strContent.contains("=") || strContent.startsWith("=") || strContent.endsWith("=")) {
            throw new InvalidContentException();
        }

        // 4. El content se añade al contenido existente[cite: 2]
        for (char c : content) {
            this.content.add(c);
        }
    }
    
    /*
     * Method to code/test
     */
    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        // 1. Si el content es null, se debe lanzar InvalidContentException[cite: 2]
        if (content == null) {
            throw new InvalidContentException();
        }

        // 2. Si el file type es PROPERTY, se debe lanzar WrongFileTypeException[cite: 2]
        if (this.type == FileType.PROPERTY) {
            throw new WrongFileTypeException();
        }

        // 3. Si algún carácter del array content es mayor que 255, se debe lanzar WrongEncodingException[cite: 2]
        for (char c : content) {
            if (c > 255) {
                throw new WrongEncodingException();
            }
        }

        // 4. El content se añade al contenido existente[cite: 2]
        for (char c : content) {
            this.content.add(c);
        }
    }			
    
    /*
     * Method to code/test
     */
    public void removeContent(int numberChars) {
        // Ignorar si numberChars es menor o igual a 0
        if (numberChars <= 0) {
            return;
        }

        // Si numberChars es mayor que el número de caracteres, se vacía content sin lanzar excepción
        if (numberChars >= this.content.size()) {
            this.content.clear();
        } else {
            // Eliminar los últimos numberChars caracteres
            for (int i = 0; i < numberChars; i++) {
                this.content.remove(this.content.size() - 1);
            }
        }
    }
    
    /*
     * getters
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