class Engine {
	void start() {
		System.out.println("Engine Started");
	}
}

class Car {
	void startCar() {
		Engine e = new Engine();
		e.start();
		System.out.println("Car Started");
	}
}

public class Composition {
	public static void main(String[] args) {
		Car c = new Car();
		c.startCar();
	}
}