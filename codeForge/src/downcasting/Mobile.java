package downcasting;

public class Mobile extends Product{
	private double displaySize;
	private int ram;
	private int rom;
	
	public Mobile()
	{
		super();
	}
	
	public Mobile(String brand, double price, double displaySize, int ram, int rom)
	{
		super(brand, price);
		this.displaySize=displaySize;
		this.ram=ram;
		this.rom=rom;
	}

	public double getDisplaySize() {
		return displaySize;
	}

	public void setDisplaySize(double displaySize) {
		this.displaySize = displaySize;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getRom() {
		return rom;
	}

	public void setRom(int rom) {
		this.rom = rom;
	}

	public void displayDetails()
	{
		System.out.println("----------Mobile----------");
		System.out.println("Brand: " + getBrand());
		System.out.println("Price: " + getPrice());
		System.out.println("Display Size: "+ getDisplaySize());
		System.out.println("Ram: " + getRam());
		System.out.println("Rom: " + getRom());
	}
}
