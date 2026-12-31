// Example of Shallow Cloning
class Students implements Cloneable {
	String name;
	int age;

	Students(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
}

public class ObjectCloning {
	public static void main(String[] args) throws CloneNotSupportedException {
		Students s1 = new Students("Tushar-Singh-Bisht", 21);
		Students s2 = (Students) s1.clone();
		System.out.println(s1.name);
		System.out.println(s2.name);
	}
}