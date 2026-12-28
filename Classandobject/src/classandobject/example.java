package classandobject;
class car{  // creating class
	String colour="Black"; // methods 
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Colour:" +colour);
		System.out.println("Speed:"+speed);
	}
}

public class example {

	public static void main(String[] args) {
	car c1=new car(); // creating object 
	                      //object divided into 2 
	                        //properties //Behaviour
	//car c2=new car();  // referenece should be different
	c1.display();
	c1.accelerate();
	}

}
