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
		this.content = new ArrayList<Character>();
		this.type = type;
		this.location = location;
    }

    /*
     * Method to code/test
     */
    public void addProperty(char[] content) throws InvalidContentException, WrongFileTypeException {
		if (content == null) {
			throw new InvalidContentException();
		}
		if (type == FileType.IMAGE) {
			throw new WrongFileTypeException();
		}
		if (!isValidProperty(content)) {
			throw new InvalidContentException();
		}

		appendContent(content);
    }
    
    /*
     * Method to code/test
     */
    public void addImageBytes(char[] content) throws InvalidContentException, WrongFileTypeException, WrongEncodingException {
		if (content == null) {
			throw new InvalidContentException();
		}
		if (type == FileType.PROPERTY) {
			throw new WrongFileTypeException();
		}
		for (char value : content) {
			if (value > 255) {
				throw new WrongEncodingException();
			}
		}

		appendContent(content);
    }			
    
    /*
     * Method to code/test
     */
    public void removeContent(int numberChars) {
		if (numberChars <= 0) {
			return;
		}
		if (numberChars >= content.size()) {
			content.clear();
			return;
		}

		content.subList(content.size() - numberChars, content.size()).clear();
    }

	private boolean isValidProperty(char[] propertyContent) {
		int separatorIndex = -1;
		for (int index = 0; index < propertyContent.length; index++) {
			if (propertyContent[index] == '=') {
				if (separatorIndex != -1) {
					return false;
				}
				separatorIndex = index;
			}
		}

		return separatorIndex > 0 && separatorIndex < propertyContent.length - 1;
	}

	private void appendContent(char[] newContent) {
		for (char value : newContent) {
			content.add(value);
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
