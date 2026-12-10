package labJ110.part2;
import labJ110.ExceptionHandler;

public class Publisher {
	private String name;
	private String city;
	ExceptionHandler obj = new ExceptionHandler();
	
	public Publisher(String name, String city) {
		setName(name);
		setCity(city);
	}
	public String getName() {
		return name;
	}
	public String getCity() {
		return city;
	}
	public void setName(String name) {
		try {
			obj.ifIllegalArgumentException(name);
			this.name = name;
		} catch (IllegalArgumentException e){
			System.out.println("Название издательства не может быть пустым");
		}
	}
	public void setCity(String city) {
		try {
			obj.ifIllegalArgumentException(name);
			this.city = city;
		} catch (IllegalArgumentException e){
			System.out.println("Город издательства не может быть пустым");
		}
	}
	
	@Override
	public String toString() {
		return "["+name+"], "+"["+city+"] ";
	}
}
