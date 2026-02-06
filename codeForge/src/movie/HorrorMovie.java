package movie;

import java.util.Objects;

public class HorrorMovie extends Movie{
	private String language = " english";
	private String Director = " john paul";
	private boolean romance = true;
	
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getDirector() {
		return Director;
	}
	public void setDirector(String director) {
		Director = director;
	}
	public boolean isRomance() {
		return romance;
	}
	public void setRomance(boolean romance) {
		this.romance = romance;
	}
}
