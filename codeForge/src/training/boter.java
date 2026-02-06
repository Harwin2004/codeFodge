package training;

import java.util.Objects;

public class boter {
	int age;
	String name;
	@Override
	public String toString() {
		return "boter [age=" + age + ", name=" + name + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		boter other = (boter) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	
}
