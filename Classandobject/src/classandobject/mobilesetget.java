package classandobject;
class Mobile{
	private String brand;
	private String model;
	private double price;
	// setter for brand
	public void setBrand(String brand) {
		this.brand=brand;
	}
	//getter for brand
	public String getBrand() {
		return brand;
	}
	//setter for model
	public void  setModel(String model) {
		this.model=model;
	}
	//getter for model
	public String getModel() {
		return model;
	}
	//setter for price
	public void setPrice(double price) {
		this.price=price;
	}
	//getter for price
	public double getPrice() {
		return price;
	}
	
}
public class mobilesetget {

	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.setBrand("Samsung");
m.setModel("s25FE");
m.setPrice(50000);
System.out.println("Brand : " +m.getBrand());
System.out.println("Model : " +m.getModel());
System.out.println("Price : " +m.getPrice());

	}

}
