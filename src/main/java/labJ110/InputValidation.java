package labJ110;

public class InputValidation {
	private String input;
	private int output;
	private int listSize;
	public InputValidation(String input, int listSize) {
		this.input = input;
		this.listSize = listSize;
	}
	
	public int menuValidation () {
		if(ifEmpty()&& ifString()) {
			if(ifLowerThanZero ()&& ifExceedingList ()) {
				return output;
			} else {
				System.out.println("Ошибка ввода!");
				return output = 0;
			} 
		} else {
			System.out.println("Ошибка ввода!");
			return output = 0;
		}
	}
	
	public boolean ifEmpty() {
		
		if(!input.isEmpty()) {
			return true;
		}
		System.out.println("Ввод не может быть пустым!");
		return false;
	}
	public boolean ifString() {
		
		try {
			int x = Integer.parseInt(input);
			output = x;
			return true;
		} catch (NumberFormatException e) {
			System.out.println("Некорректный формат ввода!");
			return false;
		}
	}
	public boolean ifLowerThanZero () {
		
		if(!(output<=0)) {
			return true;
		} 
		System.out.println("Ввод строго больше 0!");
		return false;
	}
	public boolean ifExceedingList () {
		if (!(output>listSize)) {
			return true;
		} else {
			System.out.println("Диапазон значений ввода превышен!");
			return false;
		}
	}
}
