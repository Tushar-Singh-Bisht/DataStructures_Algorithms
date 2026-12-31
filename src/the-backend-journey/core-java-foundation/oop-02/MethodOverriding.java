class Animal {
	void sound() {
		System.out.println("Animal Makes Sound");
	}
}

class Dog extends Animal {
	@Override
	void sound() {
		System.out.println("Dog Say : Bow Wow");
	}
}

class Cat extends Animal {
	@Override
	void sound() {
		System.out.println("Cat Says : Meow Meow");
	}
}

class MethodOverriding {
	public static void main(String[] args) {
		Dog d = new Dog();
		Cat c = new Cat();
		d.sound();
		c.sound();
	}
}