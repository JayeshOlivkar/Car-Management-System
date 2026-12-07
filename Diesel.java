package homeWork3_12;

import java.util.Scanner;

public class Diesel implements Fuel {
	private String name;

	public Diesel() {
		super();
	}

	public Diesel(String name) {
		super();
		this.name = name;
	}

	@Override
	public void fuelName(String fuelName) {
		// TODO Auto-generated method stub
		this.name = fuelName;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Fuel Name: ");
		setName(sc.nextLine());
	}

	@Override
	public String toString() {
		return name;
	}

}
