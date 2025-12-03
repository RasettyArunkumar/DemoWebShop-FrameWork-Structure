package youTube;

class Vehicle{
	void noOfWheels() {
		System.out.println("No of Wheels");
	}
}

class Bike extends Vehicle{
	void noOfWheels() {
		System.out.println("2 Wheels");
	}
}
class Bus extends Vehicle{
	void noOfWheels() {
		System.out.println("6 Wheels");
	}
}
class Car extends Vehicle{
	void noOfWheels() {
		System.out.println("4 of Wheels");
	}
}

class MethodDriver{
	public static void main(String[] args) {
		Vehicle v=new Bike();
		v.noOfWheels();
	}
}

