class Department {
	String name;

	Department(String name) {
		this.name = name;
	}
}

class Student {
	String name;
	Department aggregation; // Department

	Student(String name, Department aggregation) {
		this.name = name;
		this.aggregation = aggregation;
	}

	void show() {
		System.out.println(name + "Tushar Singh Bisht " + aggregation.name);
	}
}

public class Aggregation {
	public static void main(String[] args) {
		Department d = new Department("Computer Science");
		Student s = new Student("Tushar Singh Bisht", d);
		s.show();
	}
}