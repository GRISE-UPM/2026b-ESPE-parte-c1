package es.upm.grise.file;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;

import es.upm.grise.file.exceptions.InvalidContentException;
import es.upm.grise.file.exceptions.WrongEncodingException;
import es.upm.grise.file.exceptions.WrongFileTypeException;

class FileTest {

	@Test
	void constructorInitializesEmptyContentAndStoresArguments() {
		Location location = new Location(Path.of("configuration.properties"));

		File file = new File(FileType.PROPERTY, location);

		assertNotNull(file.getContent());
		assertTrue(file.getContent().isEmpty());
		assertEquals(FileType.PROPERTY, file.getType());
		assertSame(location, file.getLocation());
	}

	@Test
	void addPropertyAddsValidKeyValuePair() throws Exception {
		File file = propertyFile();

		file.addProperty("DATE=20250919".toCharArray());

		assertEquals(charactersOf("DATE=20250919"), file.getContent());
	}

	@Test
	void addPropertyAppendsToExistingContent() throws Exception {
		File file = propertyFile();
		file.addProperty("A=1".toCharArray());

		file.addProperty("B=2".toCharArray());

		assertEquals(charactersOf("A=1B=2"), file.getContent());
	}

	@Test
	void addPropertyAcceptsUnicodeCharacters() throws Exception {
		File file = propertyFile();

		file.addProperty("PAÍS=ECUADOR".toCharArray());

		assertEquals(charactersOf("PAÍS=ECUADOR"), file.getContent());
	}

	@Test
	void addPropertyRejectsNullContent() {
		File file = propertyFile();

		assertThrows(InvalidContentException.class, () -> file.addProperty(null));
	}

	@Test
	void addPropertyRejectsImageFile() {
		File file = imageFile();

		assertThrows(WrongFileTypeException.class, () -> file.addProperty("A=1".toCharArray()));
	}

	@Test
	void addPropertyRejectsContentWithoutSeparator() {
		File file = propertyFile();

		assertThrows(InvalidContentException.class, () -> file.addProperty("INVALID".toCharArray()));
	}

	@Test
	void addPropertyRejectsEmptyKey() {
		File file = propertyFile();

		assertThrows(InvalidContentException.class, () -> file.addProperty("=VALUE".toCharArray()));
	}

	@Test
	void addPropertyRejectsEmptyValue() {
		File file = propertyFile();

		assertThrows(InvalidContentException.class, () -> file.addProperty("KEY=".toCharArray()));
	}

	@Test
	void addPropertyRejectsMoreThanOneSeparator() {
		File file = propertyFile();

		assertThrows(InvalidContentException.class, () -> file.addProperty("A=B=C".toCharArray()));
	}

	@Test
	void addImageBytesAddsValuesInEightBitRange() throws Exception {
		File file = imageFile();
		char[] bytes = { 0, 127, 255 };

		file.addImageBytes(bytes);

		assertEquals(List.of((char) 0, (char) 127, (char) 255), file.getContent());
	}

	@Test
	void addImageBytesAppendsToExistingContent() throws Exception {
		File file = imageFile();
		file.addImageBytes(new char[] { 1, 2 });

		file.addImageBytes(new char[] { 3, 4 });

		assertEquals(List.of((char) 1, (char) 2, (char) 3, (char) 4), file.getContent());
	}

	@Test
	void addImageBytesRejectsNullContent() {
		File file = imageFile();

		assertThrows(InvalidContentException.class, () -> file.addImageBytes(null));
	}

	@Test
	void addImageBytesRejectsPropertyFile() {
		File file = propertyFile();

		assertThrows(WrongFileTypeException.class, () -> file.addImageBytes(new char[] { 1 }));
	}

	@Test
	void addImageBytesRejectsValueAbove255WithoutPartialChanges() throws Exception {
		File file = imageFile();
		file.addImageBytes(new char[] { 10 });

		assertThrows(WrongEncodingException.class, () -> file.addImageBytes(new char[] { 20, 256, 30 }));
		assertEquals(List.of((char) 10), file.getContent());
	}

	@Test
	void removeContentDeletesRequestedCharactersFromEnd() throws Exception {
		File file = propertyFile();
		file.addProperty("KEY=VALUE".toCharArray());

		file.removeContent(5);

		assertEquals(charactersOf("KEY="), file.getContent());
	}

	@Test
	void removeContentClearsContentWhenNumberEqualsSize() throws Exception {
		File file = propertyFile();
		file.addProperty("A=1".toCharArray());

		file.removeContent(3);

		assertTrue(file.getContent().isEmpty());
	}

	@Test
	void removeContentClearsContentWhenNumberExceedsSize() throws Exception {
		File file = propertyFile();
		file.addProperty("A=1".toCharArray());

		assertDoesNotThrow(() -> file.removeContent(10));
		assertTrue(file.getContent().isEmpty());
	}

	@Test
	void removeContentWithZeroLeavesContentUnchanged() throws Exception {
		File file = propertyFile();
		file.addProperty("A=1".toCharArray());

		file.removeContent(0);

		assertEquals(charactersOf("A=1"), file.getContent());
	}

	private File propertyFile() {
		return new File(FileType.PROPERTY, new Location(Path.of("configuration.properties")));
	}

	private File imageFile() {
		return new File(FileType.IMAGE, new Location(Path.of("image.png")));
	}

	private List<Character> charactersOf(String value) {
		return value.chars().mapToObj(character -> (char) character).toList();
	}
	
}
