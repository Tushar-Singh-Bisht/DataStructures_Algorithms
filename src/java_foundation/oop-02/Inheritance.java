class Animal {
	void eat() {
		System.out.println("Dog is Eating Food");
	}
}

class Dog extends Animal {
	void bark() {
		System.out.println("Dog is Barking Loudly");
	}
}

public class Inheritance {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();
		d.bark();
	}
}