public class ThisKeyword {
	int x;

	// Constructor With one keyword 'x'
	public ThisKeyword(int x) {
		this.x = x; // Refers To the class Variable 'x'
	}

	public static void main(String[] args) {
		// Create an object of Main and pass the value 5 to the constructor
		ThisKeyword myKeyword = new ThisKeyword(10);
		System.out.println(myKeyword.x);
	}
}