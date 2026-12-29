package classandobject;
class Car{
      String brand;
      String model;
      static int wheels=4; //static variable ---> common to all 
      Car(String brand, String model){
    	  this.brand=brand;
    	  this.model=model;
      }
       void display() {  // method
    	  System.out.println(brand);
    	  System.out.println(model);
    	  System.out.println(wheels);
      }
}
public class carstatic {

	public static void main(String[] args) {
		Car c1=new Car("BMW","X5");
		Car c2=new Car("Audi","A6");
		Car c3=new Car("Benz","C-Class");
		c1.display();
		c2.display();
		c3.display();
		}
		
	}


