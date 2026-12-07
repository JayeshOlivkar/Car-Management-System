package homeWork3_12;

import java.util.Scanner;

public class CNG implements Fuel {
	private String name;

	public CNG() {
		super();
	}

	public void setName(String name) {
		this.name = name;
	}

	public CNG(String name) {
		super();
		this.name = name;
	}

	@Override
	public void fuelName(String fuelName) {
		this.name = fuelName;
	}

	public String getName() {
		return name;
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
