
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class TryWithResources {

	public static void main(String[] args) {

		try (BufferedReader br = new BufferedReader(new FileReader("abc.txt"))) {

			String line = br.readLine();

			System.out.println(line);

		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}

		System.out.println("Program continues...");
	}
}
