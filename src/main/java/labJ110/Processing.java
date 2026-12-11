package labJ110;

public abstract class Processing {}

class Menu extends Processing {
	
	private String[] mainMenu = {"1. Create\n2. Print\n3. Exit"};
	
	public String getMainMenu() {
		return mainMenu[0];
	}
}



class Create extends Processing {
	private String[] lab1Menu = 
		{
			"Введите название страны:",
			"Введите площадь (км²):",
			"Введите население:",
			"Есть ли столица? (y/n):",
			"Введите название столицы:",
			"Введите население столицы:"
		};
	public String getLab1MenuItem(int item) {
		return lab1Menu[item];
	}
	
	
	public String[] getLab1Menu() {
		return lab1Menu;
	}
	

	public boolean getChoiceOfTwo (String inValue) {
		
		if(inValue.equals("y")||inValue.equals("n")) {
			return true;
		}
		return false;
	}
	
}

class Print extends Processing {
	private String[] lab1Print = 
		{
				"1. Вывести все страны",
				"2. Вывести плотность населения"
		};
	
	public void getLab1Print() {
		for (int num = 0; num < lab1Print.length; num++) {
			System.out.println(lab1Print[num]);
		}
	}
	
}

class Exit extends Processing {
	
	private boolean running = true;
	
	public boolean getRunning() {
		return running;
	}
	
	public boolean shutdown () {
		return running = false;
	}
	
}

