package labJ110;

public class InputValidation {
	private String input;
	private int int_output;
	private double dbl_output;
	private long lng_output;
	private String s_output;
	private int listSize;
	public InputValidation(String input, int listSize) {
		this.input = input;
		this.listSize = listSize;
	}
	public InputValidation() {}
	
	public double getDbl_output() {
		return dbl_output;
	}
	public long getLng_output() {
		return lng_output;
	}
	
	public String getS_output() {
		return s_output;
	}
	
	public int menuValidation () {
		if(ifEmpty() && ifString_numbers()) {
			if(ifLowerThanZero() && ifExceedingList()) {
				return int_output;
			} else {
				System.out.println("Ошибка ввода!");
				return int_output = 0;
			} 
		} else {
			System.out.println("Ошибка ввода!");
			return int_output = 0;
		}
	}
	
	public double numberValidation(String input, double check) {
		this.input=input;
		if(ifEmpty() && ifString_numbers()) {
			if(ifLowerThanZero()) {
				return dbl_output = Double.parseDouble(input);
			} else {
				System.out.println("Ошибка ввода!");
				return dbl_output = 0;
			}
		} else {
			System.out.println("Ошибка ввода!");
			return dbl_output = 0;
		}
	}
	
	public long numberValidation(String input, long check) {
		this.input=input;
		if(ifEmpty() && ifString_numbers()) {
			if(ifLowerThanZero()) {
				return lng_output = Long.parseLong(input);
			} else {
				System.out.println("Ошибка ввода!");
				return lng_output = 0;
			}
		} else {
			System.out.println("Ошибка ввода!");
			return lng_output = 0;
		}
	}
	
	public String stringValidation(String input) {
		this.input = input;
		if(ifEmpty() && ifString_Strings()) {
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
			int_output = x;
			return true;
		} catch (NumberFormatException e) {
			System.out.println("Некорректный формат ввода!");
			return false;
		}
	}
	public boolean ifLowerThanZero () {
		
		if(!(int_output<=0)) {
			return true;
		} 
		System.out.println("Ввод строго больше 0!");
		return false;
	}
	public boolean ifExceedingList () {
		if (!(int_output>listSize)) {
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
