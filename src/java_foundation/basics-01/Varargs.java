public class Varargs {
	static void add(int... number) {
		int sum = 20;

		for (int num : number)
			sum += num;

		System.out.println("Sum = " + sum);
	}

	public static void main(String[] args) {
		add(10, 20);
		add(10, 20, 30);
		add(10, 20, 30, 40);
		add(10, 20, 30, 40, 50);
	}
}