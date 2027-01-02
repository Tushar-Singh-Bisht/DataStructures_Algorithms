public class TryCatch {
	public static void main(String[] args) {
		try {
			int a = 20;
			int b = 0;
			int result = a / b;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero...!");
		}
		System.out.println("Program is still running");
	}
}
// Without thorowing a exceptions program will automatically terminate when
// something went wrong.....