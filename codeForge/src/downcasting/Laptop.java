package downcasting;

public class Laptop extends Product{
	private String windowsVersion;
	private int batteryCapacity;
	
	public Laptop() {
		super();
	}

	public Laptop(String brand, double price, String windowsVersion, int batteryCapacity) {
		super(brand, price);
		this.windowsVersion = windowsVersion;
		this.batteryCapacity = batteryCapacity;
	}

	public String getWindowsVersion() {
		return windowsVersion;
	}

	public void setWindowsVersion(String windowsVersion) {
		this.windowsVersion = windowsVersion;
	}

	public int getBatteryCapacity() {
		return batteryCapacity;
	}

	public void setBatteryCapacity(int batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	
	public void displayDetails()
	{
		System.out.println("----------Laptop----------");
		System.out.println("Brand: " + getBrand());
		System.out.println("Price: " + getPrice());
		System.out.println("Windows Version: " + getWindowsVersion());
		System.out.println("Battery Capacity: " + getBatteryCapacity());
	}
}
