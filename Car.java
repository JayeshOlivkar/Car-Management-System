package homeWork3_12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;

public class Car extends Vehical implements Comparable<Car>, Comparator<Car> {
	private String carModel;
	private String transmissionType;
	private String carType;
	private boolean sunroof;

	private Fuel fuel;

	private static ArrayList<Car> cars = new ArrayList<>();

	public Car(String carModel, String transmissionType, String carType, boolean sunroof, Fuel fuel) {
		super();
		this.carModel = carModel;
		this.transmissionType = transmissionType;
		this.carType = carType;
		this.fuel = fuel;
		this.sunroof = sunroof;
	}

	public Fuel getFuel() {
		return fuel;
	}

	public void setFuel(Fuel fuel) {
		this.fuel = fuel;
	}

	public String getCarModel() {
		return carModel;
	}

	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}

	public String getTransmissionType() {
		return transmissionType;
	}

	public void setTransmissionType(String transmissionType) {
		this.transmissionType = transmissionType;
	}

	public String getCarType() {
		return carType;
	}

	public void setCarType(String carType) {
		this.carType = carType;
	}

	public boolean isSunroof() {
		return sunroof;
	}

	public void setSunroof(boolean sunroof) {
		this.sunroof = sunroof;
	}

	public Car() {
		super();
	}

	public void options() {
		Scanner sc = new Scanner(System.in);
		int choice = 0;

		while (choice != 18) {
			System.out.println("\n----- CAR MANAGEMENT SYSTEM -----");

			System.out.println("1. Add Car");
			System.out.println("2. Search Car");
			System.out.println("3. Update Car");
			System.out.println("4. Delete Car");
			System.out.println("5. Display All Cars");
			System.out.println("6. Sort And Show");
			System.out.println("7. Print All Cars");
			System.out.println("8. Total Price of Cars");
			System.out.println("9. Average Price");
			System.out.println("10. Count Cars");
			System.out.println("11. Max Price");
			System.out.println("12. Min Price");
			System.out.println("13. Cars that have Petrol as Fuel");
			System.out.println("14. Cars that have Diesel as Fuel");
			System.out.println("15. Cars that have CNG as Fuel");
			System.out.println("16. Sort from Lower to Higher");
			System.out.println("17. Sort from Higher To Lower");

			System.out.println("Choose Option:");

			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				addCar();
				break;

			case 2:
				searchCar();
				break;

			case 3:
				updateCar();
				break;

			case 4:
				deleteCar();
				break;

			case 5:
				showCars();
				break;

			case 6:
				sort();
				break;

			case 7:
				System.out.println("without Stream API");
				printAllCars();
				System.out.println("With Stream API");
				printCarS();
				break;

			case 8:
				System.out.println("without Stream API");
				totalPrice();
				System.out.println("With Stream API");
				totalPriceS();
				break;

			case 9:
				System.out.println("without Stream API");
				avgPrice();
				System.out.println("With Stream API");
				averagePriceS();
				break;

			case 10:
				System.out.println("without Stream API");
				countCars();
				System.out.println("With Stream API");
				countCarsS();
				break;

			case 11:
				System.out.println("without Stream API");
				maxPrice();
				System.out.println("With Stream API");
				maxPriceS();
				break;

			case 12:
				System.out.println("without Stream API");
				minPrice();
				System.out.println("With Stream API");
				minPriceS();
				break;

			case 13:
				System.out.println("without Stream API");
				petrolasFuel();
				System.out.println("With Stream API");
				petrolCarsS();
				break;

			case 14:
				System.out.println("without Stream API");
				dieselasFuel();
				System.out.println("With Stream API");
				dieselCarsS();
				break;

			case 15:
				System.out.println("without Stream API");
				cngasFuel();
				System.out.println("With Stream API");
				cngCarsS();
				break;

			case 16:
				System.out.println("Stream API");
				sortHighToLow();
				break;

			case 17:
				System.out.println("Stream API");
				sortLowToHigh();
				break;

			case 18:
				
				System.out.println("Thank You!");
				break;

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}

	public void selecFuel() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Fuel Type: ");
		System.out.println("Select Fuel:");
		System.out.println("1. Petrol");
		System.out.println("2. Diesel");
		System.out.println("3. CNG");

		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			fuel = new Petrol();
			fuel.fuelName("Petrol");
			break;

		case 2:
			fuel = new Diesel();
			fuel.fuelName("Diesel");
			break;

		case 3:
			fuel = new CNG();
			fuel.fuelName("CNG");
			break;
		default:
			System.out.println("Invalid Fuel Choice");
			fuel = null;
		}
	}

	@Override
	public void acceptData() {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name: ");
		setName(sc.nextLine());
		System.out.println("Enter Brand: ");
		setBrand(sc.nextLine());
		System.out.println("Enter Color: ");
		setColor(sc.nextLine());
		selecFuel();
		if (fuel == null) {
			return;
		}
		System.out.println("Enter Engine Capacity ");
		setEngineCapacity(sc.nextDouble());
		System.out.println("Enter Mileage: ");
		setMileage(sc.nextDouble());
		System.out.println("Enter Speed: ");
		setSpeed(sc.nextInt());
		System.out.println("Enter No Of Wheels: ");
		setNofwheels(sc.nextInt());
		System.out.println("Enter Price: ");
		setPrice(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter Car Model: ");
		setCarModel(sc.nextLine());
		System.out.println("Enter Transmission Type: ");
		setTransmissionType(sc.nextLine());
		System.out.println("Enter Car Type: ");
		setCarType(sc.nextLine());
		System.out.println("Has a Sunroof: ");
		setSunroof(sc.nextBoolean());
	}

	public static void addCar() {
		if (cars.size() < 5) {
			Car c = new Car();
			c.acceptData();

			if (c.getFuel() != null) {
				cars.add(c);
				System.out.println("Car Added Successfully!");
			} else {
				System.out.println("Car Not Added! Invalid Fuel Choice.");
			}
		} else {
			System.out.println("5 Cars Add");
		}
	}

	public static void searchCar() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Car Name:");
		String name = sc.nextLine();

		boolean found = false;

		for (int i = 0; i < cars.size(); i++) {

			if (cars.get(i).getName().equalsIgnoreCase(name)) {

				cars.get(i).showData();
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Car Not Found!");
		}
	}

	public static void updateCar() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Car Name to Update:");
		String name = sc.nextLine();

		boolean found = false;

		for (int i = 0; i < cars.size(); i++) {

			if (cars.get(i).getName().equalsIgnoreCase(name)) {

				System.out.println("Enter Updated Details:");

				cars.get(i).acceptData();

				if (cars.get(i).getFuel() != null) {
					System.out.println("Car Updated Successfully!");
				} else {
					System.out.println("Invalid Fuel Choice!");
				}

				found = true;
				break;
			}
		}
	}

	public static void deleteCar() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Car Name to Delete:");
		String name = sc.nextLine();

		boolean found = false;

		for (int i = 0; i < cars.size(); i++) {

			if (cars.get(i).getName().equalsIgnoreCase(name)) {

				cars.remove(i);

				System.out.println("Car Deleted Successfully!");

				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Car Not Found!");
		}

		if (!found) {
			System.out.println("Car Not Found!");
		}
	}

	public static void showCars() {

		if (cars.isEmpty()) {
			System.out.println("No Cars Available!");
			return;
		}

		for (int i = 0; i < cars.size(); i++) {

			System.out.println("\nCar Number: " + (i + 1));

			cars.get(i).showData();
		}
	}

	@Override
	public void showData() {
		// TODO Auto-generated method stub
		System.out.println("Vehical's Details");
		System.out.println("Name: " + getName());
		System.out.println("Brand Name: " + getBrand());
		System.out.println("Color: " + getColor());
		System.out.println("Fuel Type: " + fuel);
		System.out.println("Engine Capacity: " + getEngineCapacity());
		System.out.println("Mileage: " + getMileage());
		System.out.println("Speed: " + getSpeed());
		System.out.println("Wheels: " + getNofwheels());
		System.out.println("Price: " + getPrice());
		System.out.println("Car Model: " + getCarModel());
		System.out.println("Transmission: " + getTransmissionType());
		System.out.println("Car Type: " + getCarType());
		System.out.println("Sunroof: " + isSunroof());
	}

	public static void printCar() {
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			System.out.println(c);
		}
	}

	@Override
	public String toString() {
		return super.toString() + "Car [carModel=" + carModel + ", transmissionType=" + transmissionType + ", carType="
				+ carType + ", sunroof=" + sunroof + ", Fuel Type = " + fuel + "]";
	}

//	Operations Without Stream API

//1.
	public void printAllCars() {
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			System.out.println(c);
		}
	}

//2.
	public void totalPrice() {
		double total = 0;
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			total = total + c.getPrice();
		}
		System.out.println("Total Price Of Cars: " + total);
	}

//3.
	public void avgPrice() {
		double total = 0;
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			total = total + c.getPrice();
		}
		double avg = total / cars.size();
		System.out.println("Average: " + avg);
	}

//4.
	public void countCars() {
		int count = cars.size();
		System.out.println(count);
	}

//5.
	public void maxPrice() {
		double max = 0;
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			if (max < c.getPrice()) {
				max = c.getPrice();
			}
		}
		System.out.println("Max: " + max);
	}

//6.
	public void minPrice() {
		double min = 0;
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			if (min < c.getPrice()) {
				min = c.getPrice();
			}
		}
		System.out.println("Max: " + min);
	}

//7.
	public void petrolasFuel() {
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			if (c.getFuel() instanceof Petrol) {
				System.out.println(c);
			}
		}
	}

//8.
	public void dieselasFuel() {
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			if (c.getFuel() instanceof Diesel) {
				System.out.println(c);
			}
		}
	}

//9.
	public void cngasFuel() {
		Iterator<Car> car_itr = cars.iterator();
		while (car_itr.hasNext()) {
			Car c = car_itr.next();
			if (c.getFuel() instanceof CNG) {
				System.out.println(c);
			}
		}
	}

//10.
	@Override
	public int compareTo(Car o) {
		if (this.getPrice() > o.getPrice()) {
			return 1;
		} else if (this.getPrice() < o.getPrice()) {
			return -1;
		} else {
			return 0;
		}
	}

//11.
	@Override
	public int compare(Car o1, Car o2) {
		// TODO Auto-generated method stub
		if (o1.getPrice() > o2.getPrice()) {
			return -1;
		} else if (o1.getPrice() < o2.getPrice()) {
			return 1;
		} else {
			return 0;
		}
	}

	public void sort() {
		Collections.sort(cars);
		Collections.sort(cars, new Car());
		System.out.println("Car Sorted");
		printCar();
	}

//	Operation with Stream API
//1.
	public void printCarS() {

		cars.stream().forEach(c -> System.out.println(c));

	}

//2.
	public void totalPriceS() {

		double total = cars.stream().mapToDouble(c -> c.getPrice()).sum();

		System.out.println("Total Price: " + total);
	}

//3.
	public void averagePriceS() {

		double avg = cars.stream().mapToDouble(c -> c.getPrice()).average().orElse(0);

		System.out.println("Average Price: " + avg);
	}

//4.
	public void countCarsS() {

		long count = cars.stream().count();

		System.out.println("Total Cars: " + count);
	}

//5.
	public void maxPriceS() {

		double max = cars.stream().mapToDouble(c -> c.getPrice()).max().orElse(0);

		System.out.println("Maximum Price: " + max);
	}

//6.
	public void minPriceS() {

		double min = cars.stream().mapToDouble(c -> c.getPrice()).min().orElse(0);

		System.out.println("Minimum Price: " + min);
	}

//7.
	public void petrolCarsS() {

		cars.stream().filter(c -> c.getFuel() instanceof Petrol).forEach(c -> System.out.println(c));
	}

//8.
	public void dieselCarsS() {

		cars.stream().filter(c -> c.getFuel() instanceof Diesel).forEach(c -> System.out.println(c));
	}

//9.
	public void cngCarsS() {

		cars.stream().filter(c -> c.getFuel() instanceof CNG).forEach(c -> System.out.println(c));
	}

//10.
	public void sortLowToHigh() {

		cars.stream().sorted(Comparator.comparingDouble(c -> c.getPrice())).forEach(c -> System.out.println(c));
	}

//11.
	public void sortHighToLow() {

		cars.stream().sorted(Comparator.comparingDouble((Car c) -> c.getPrice()).reversed())
				.forEach(c -> System.out.println(c));
	}
}
