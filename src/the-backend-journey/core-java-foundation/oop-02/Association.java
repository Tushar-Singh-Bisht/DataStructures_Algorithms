class Student {
	String name;

	Student(String name) {
		this.name = name;
	}
}

class Teacher {
	void teach(Student s) {
		System.out.println("Teacher Is Teaching : " + s.name);
	}
}

public class Association {
	public static void main(String[] args) {
		Student s = new Student("Tushar Singh Bisht");
		Teacher t = new Teacher();
		t.teach(s);
	}
}