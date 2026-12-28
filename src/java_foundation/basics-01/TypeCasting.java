public class TypeCasting {
	public static void main(String[] args) {

		// Widening Casting
		int num = 20;
		double num2 = num; // Automatic Casting ~ Int to double
		System.out.println(num2);

		// Narrowing Casting
		double num3 = 9.78d;
		int myInt = (int) num3; // Manual Casting ~ Double to int
		System.out.println(myInt);
	}
}