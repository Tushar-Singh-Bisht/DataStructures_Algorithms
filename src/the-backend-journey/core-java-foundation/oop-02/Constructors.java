public class Constructors {
	int x;

	// Creating A Constructor With the parameter 'Y' for the "Main Class" -- Which Initialize the object
	public Constructors(int y) {
		x = y;
	}

	public static void main(String[] args) {
		Constructors myConstructor = new Constructors(10); // Initializing Object with adding a value of parameeter 'Y  = 10'
		System.out.println(myConstructor.x);
	}
}