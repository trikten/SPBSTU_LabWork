package labJ110;

public class InputValidation {
	private String input;
	private int num_output;
	private String s_output;
	private int listSize;
	public InputValidation(String input, int listSize) {
		this.input = input;
		this.listSize = listSize;
	}
	public InputValidation(String input) {
		this.input = input;
	}
	
	public int menuValidation () {
		if(ifEmpty()&& ifString_numbers()) {
			if(ifLowerThanZero ()&& ifExceedingList ()) {
				return num_output;
			} else {
				System.out.println("Ошибка ввода!");
				return num_output = 0;
			} 
		} else {
			System.out.println("Ошибка ввода!");
			return num_output = 0;
		}
	}
	
	public String stringValidation() {
		if(ifEmpty()&&ifString_Strings()) {
			return s_output.toUpperCase();
		} else {
			return "none";
		}
	}
	
	
	public boolean ifEmpty() {
		
		if(!input.isEmpty()) {
			return true;
		}
		System.out.println("Ввод не может быть пустым!");
		return false;
	}
	public boolean ifString_numbers() {
		
		try {
			int x = Integer.parseInt(input);
			num_output = x;
			return true;
		} catch (NumberFormatException e) {
			System.out.println("Некорректный формат ввода!");
			return false;
		}
	}
	public boolean ifLowerThanZero () {
		
		if(!(num_output<=0)) {
			return true;
		} 
		System.out.println("Ввод строго больше 0!");
		return false;
	}
	public boolean ifExceedingList () {
		if (!(num_output>listSize)) {
			return true;
		} else {
			System.out.println("Диапазон значений ввода превышен!");
			return false;
		}
	}
	public boolean ifString_Strings() {
		try {
			Integer.parseInt(input);
			System.out.println("Некорректный формат ввода!");
			return false;
		} catch (NumberFormatException e) {
			s_output = input;
			return true;
		}
		
	}
}
