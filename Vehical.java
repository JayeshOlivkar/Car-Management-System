package homeWork3_12;

public abstract class Vehical {
	private String name, brand, color;
	private double engineCapacity, mileage, price;
	private int speed, nofwheels;

	public Vehical() {
		super();
	}

	public Vehical(String name, String brand, String color, double engineCapacity, double mileage, double price,
			int speed, int nofwheels) {
		super();
		this.name = name;
		this.brand = brand;
		this.color = color;
		this.engineCapacity = engineCapacity;
		this.mileage = mileage;
		this.price = price;
		this.speed = speed;
		this.nofwheels = nofwheels;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getEngineCapacity() {
		return engineCapacity;
	}

	public void setEngineCapacity(double engineCapacity) {
		this.engineCapacity = engineCapacity;
	}

	public double getMileage() {
		return mileage;
	}

	public void setMileage(double mileage) {
		this.mileage = mileage;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public int getNofwheels() {
		return nofwheels;
	}

	public void setNofwheels(int nofwheels) {
		this.nofwheels = nofwheels;
	}

	public abstract void acceptData();

	public abstract void showData();

	@Override
	public String toString() {
		return "Vehical [name=" + name + ", brand=" + brand + ", color=" + color + ", fuelType=" + ", engineCapacity="
				+ engineCapacity + ", mileage=" + mileage + ", price=" + price + ", speed=" + speed + ", nofwheels="
				+ nofwheels + "]";
	}

}
