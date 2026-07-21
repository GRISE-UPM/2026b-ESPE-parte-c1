package es.upm.grise.file;

import java.util.Base64;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

public class File {

    private String name;
    private FileType type;
    private Location location;
    private byte[] content;

    public File(String name, FileType type, Location location) throws WrongFileTypeException {
        if (name == null || name.trim().isEmpty() || location == null) {
            throw new IllegalArgumentException("El nombre y la localización son obligatorios.");
        }
        this.name = name;
        this.setLocation(location);
        this.setFileType(type);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.name = name;
    }

    public FileType getType() {
        return type;
    }

    public void setFileType(FileType type) throws WrongFileTypeException {
        if (type == null) {
            throw new WrongFileTypeException();
        }
        this.type = type;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        if (location == null) {
            throw new IllegalArgumentException("La localización no puede ser nula.");
        }
        this.location = location;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) throws InvalidContentException {
        if (content == null || content.length == 0) {
            throw new InvalidContentException();
        }
        this.content = content;
    }

    public String getBase64Content() {
        if (this.content == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(this.content);
    }

    public void setBase64Content(String base64Content) throws InvalidContentException, WrongEncodingException {
        if (base64Content == null || base64Content.trim().isEmpty()) {
            throw new InvalidContentException();
        }
        try {
            this.content = Base64.getDecoder().decode(base64Content);
        } catch (IllegalArgumentException e) {
            throw new WrongEncodingException();
        }
    }
}