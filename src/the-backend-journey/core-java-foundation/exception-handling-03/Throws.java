import java.io.FileReader;
import java.io.IOException;

public class Throws {
	static void readFile() throws IOException {
		FileReader file = new FileReader("abc.txt");
		System.out.println("File Opend Successfully");
		file.close();
	}

	public static void main(String[] args) {
		try {
			readFile();
		} catch (IOException e) {
			System.out.println("Exception Handled : " + e.getMessage());
		}
		System.out.println("Program is Still Running.....");
	}
}