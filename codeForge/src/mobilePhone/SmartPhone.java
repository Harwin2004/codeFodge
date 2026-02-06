package mobilePhone;

public class SmartPhone implements Camera, MusicPlayer{

	@Override
	public void powerOn() {
		System.out.println("power on");
	}

	@Override
	public void playMusic() {
		System.out.println("play music");
	}

	@Override
	public void stopMusic() {
		System.out.println("stop music");
	}

	@Override
	public void takePhoto() {
		System.out.println("take photo");
	}

	@Override
	public void recordVideo() {
		System.out.println("record video");
	}

}
