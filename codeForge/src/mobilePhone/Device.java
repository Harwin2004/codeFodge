package mobilePhone;

public interface Device {
	int VERSION = 1;
	void powerOn();
	
	default void driveInfo() {
		System.out.println("version : " + VERSION);
	}
	
}
