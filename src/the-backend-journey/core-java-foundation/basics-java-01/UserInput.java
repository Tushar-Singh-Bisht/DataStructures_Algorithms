import java.util.Scanner;

public class UserInput {
	public static void main(String[] args) {
		Scanner inpuScanner = new Scanner(System.in);

		System.out.println("Enter Your Name ~ ");

		String name = inpuScanner.nextLine();

		System.out.println("Hello..." + name + "!!");

		inpuScanner.close();
	}
}