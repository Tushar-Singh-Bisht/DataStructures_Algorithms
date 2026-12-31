class Student {
	static String collage = "IGNOU";
	String name;
}

public class StaticKeyword {
	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
		s1.name = "Tushar";
		s2.name = "Bisht";
		System.out.println(Student.collage);
	}
}