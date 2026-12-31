class outerClass {
	int x = 20;

	class innerClass {
		int y = 10;
	}
}

public class InnerClasses {
	public static void main(String[] args) {
		outerClass myOuter = new outerClass(); // Outer Class Object
		outerClass.innerClass myInner = myOuter.new innerClass(); // Inner Class Object
		System.out.println(myInner.y + myOuter.x);
	}
}