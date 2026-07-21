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
        this.type = type;
        this.location = location;
        this.content = new ArrayList<>();
    }

    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
        if (content == null) {
            throw new InvalidContentException();
        }
        
        // Asumiendo que el enum FileType tiene el valor IMAGE
        if (this.type != null && this.type.name().equals("IMAGE")) {
            throw new WrongFileTypeException();
        }

        int equalsCount = 0;
        int equalsIndex = -1;
        
        for (int i = 0; i < content.length; i++) {
            if (content[i] == '=') {
                equalsCount++;
                equalsIndex = i;
            }
        }

        // Debe haber exactamente un '=', y no puede estar al principio (clave vacía) ni al final (valor vacío)
        if (equalsCount != 1 || equalsIndex == 0 || equalsIndex == content.length - 1) {
            throw new InvalidContentException();
        }

        for (char c : content) {
            this.content.add(c);
        }
    }

    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
        if (content == null) {
            throw new InvalidContentException();
        }
        
        // Asumiendo que el enum FileType tiene el valor PROPERTY
        if (this.type != null && this.type.name().equals("PROPERTY")) {
            throw new WrongFileTypeException();
        }

        for (char c : content) {
            if (c > 255) {
                throw new WrongEncodingException();
            }
        }

        for (char c : content) {
            this.content.add(c);
        }
    }

    public void removeContent(int numberChars) {
        if (numberChars <= 0) {
            return;
        }
        
        if (numberChars >= this.content.size()) {
            this.content.clear();
        } else {
            int targetSize = this.content.size() - numberChars;
            // Se eliminan los últimos caracteres usando subList por eficiencia
            this.content.subList(targetSize, this.content.size()).clear();
        }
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
}