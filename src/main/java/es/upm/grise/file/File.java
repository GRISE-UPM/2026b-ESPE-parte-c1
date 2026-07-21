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
        this.content = new ArrayList<>(); // Content vacío, pero no null
        this.type = type;
        this.location = location;
    	
    }

    /*
     * Method to code/test
     */
    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
        // Validación 1: content null
        if (content == null) {
            throw new InvalidContentException();
        }

        // Validación 2: tipo incorrecto (IMAGE)
        if (this.type == FileType.IMAGE) {
            throw new WrongFileTypeException();
        }

        // Validación 3: formato clave=valor
        String strContent = new String(content);
        if (!strContent.contains("=") || strContent.indexOf('=') == 0) {
            throw new InvalidContentException();
        }

        // Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }
    }	

    
    /*
     * Method to code/test
     */
    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
    	// Validación 1: content null
        if (content == null) {
            throw new InvalidContentException();
        }

        // Validación 2: tipo incorrecto (PROPERTY)
        if (this.type == FileType.PROPERTY) {
            throw new WrongFileTypeException();
        }

        // Validación 3: rango de caracteres (> 255)
        for (char c : content) {
            if (c > 255) {
                throw new WrongEncodingException();
            }
        }

        // Añadir al contenido existente
        for (char c : content) {
            this.content.add(c);
        }

    }			
    
    /*
     * Method to code/test
     */
    public void removeContent(int numberChars) {
        if (numberChars >= content.size()) {
            content.clear(); // Vacía content si numberChars es mayor al tamaño actual
        } else {
            for (int i = 0; i < numberChars; i++) {
                content.remove(content.size() - 1); // Borra los últimos caracteres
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
