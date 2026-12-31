
class Animal {
	public void animalSound() {
		System.out.println("Animal Makes Sound");
	}
}

class Dog extends Animal {
	@Override
	public void animalSound() {
		System.out.println("Dog Does Bark");
	}
}

class Cat extends Animal {
	@Override
	public void animalSound() {
		System.out.println("Cat Does Meowss");
	}
}

public class Polymorphism {
	public static void main(String[] args) {

		Animal myAnimal = new Animal();
		Animal myDog = new Dog();
		Animal myCat = new Cat();

		myAnimal.animalSound();
		myDog.animalSound();
		myCat.animalSound();
	}
}
