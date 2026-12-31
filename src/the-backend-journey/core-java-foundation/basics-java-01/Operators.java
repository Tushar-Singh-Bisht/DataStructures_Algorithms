
public class Operators {
	public static void main(String[] args) {

		int num = 20, num2 = 30, num3 = 40,
				num4 = 50, num5 = 70;

		// Arithmetic Operators
		System.out.println(num + num3);
		System.out.println(num3 - num);
		System.out.println(num2 * num);
		System.out.println(num4 / num2);
		System.out.println(num5 % num2);

		// Unary Operators
		System.out.println(+num);
		System.out.println(-num);
		System.out.println(++num);
		System.out.println(num++);
		System.out.println(--num);
		System.out.println(num--);

		// Assignment Operators
		num += num2;
		System.out.println(num);

		num -= num3;
		System.out.println(num);

		num *= num2;
		System.out.println(num);

		num /= num2;
		System.out.println(num);

		num %= num2;
		System.out.println(num);

		// Relational Operators
		System.out.println(num == num2);
		System.out.println(num != num2);
		System.out.println(num > num2);
		System.out.println(num < num2);
		System.out.println(num >= num2);
		System.out.println(num <= num2);

		// Logical Operators
		System.out.println(num > num2 && num3 > num4);
		System.out.println(num < num2 || num3 > num4);
		System.out.println(!(num > num2));

		// Bitwise Operators
		System.out.println(num & num2);
		System.out.println(num | num2);
		System.out.println(num ^ num2);
		System.out.println(~num);

		// Shift Operators
		System.out.println(num << 2);
		System.out.println(num >> 2);
		System.out.println(num >>> 2);

		// Ternary Operator
		System.out.println(num > num2 ? num : num2);

		// instanceof Operator
		String name = "Java";
		System.out.println(name instanceof String);

	}
}
