package labJ110.part1;
import labJ110.CreateUtil;
import labJ110.ExitUtil;
import labJ110.MainMenu;
import java.util.Scanner;
import labJ110.InputValidation;

public class Main {

	public static void main(String[] args) {
		final int arraySize = 2;
		Menu mainMenu = new Menu();
		Create l1 = new Create();
		Exit cycle = new Exit();
		Scanner sc = new Scanner(System.in);
		Country[] vault = new Country[arraySize];
		int vaultStack = 0;
		
		while(cycle.getRunning()) {//Main cycle
			
			System.out.println(mainMenu.getMainMenu());
			String inValue = sc.nextLine().trim();
			InputValidation menuChoice = new InputValidation(inValue,3);
			
			
			switch(menuChoice.menuValidation()) {
			case 1-> 
			{
				 String capitalName = null; 
				 String name = null;
				 double area = 0;
				 long population = 0;
				 long capitalPopulation = 0;
				
					for (int i = 0; i < l1.getLab1Menu().length;) {

						switch (i) {

						case 0 -> { // Assigning country name

							System.out.println(l1.getLab1MenuItem(i));
							String input = sc.nextLine();

							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							}

							try {
								Integer.parseInt(input);
								System.out.println("Недопустимый формат ввода!");
								continue;
							} catch (NumberFormatException e) {
								name = input.toUpperCase();
								i++;
							}

						}

						case 1 -> { // Assigning country area

							System.out.println(l1.getLab1MenuItem(i));
							String input = sc.nextLine();

							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							}

							try {
								area = Double.parseDouble(input);
								i++;
							} catch (NumberFormatException e) {
								System.out.println("Недопустимый формат ввода!");
								continue;
							}

						}
						case 2 -> { // Assigning country population

							System.out.println(l1.getLab1MenuItem(i));
							String input = sc.nextLine();

							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							}

							try {
								population = Long.parseLong(input);
								i++;
							} catch (NumberFormatException e) {
								System.out.println("Недопустимый формат ввода!");
								continue;
							}

						}

						case 3 -> { // To continue selection

							System.out.println(l1.getLab1MenuItem(i));

							String input = sc.nextLine().trim().toLowerCase();

							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							} else {

								while (l1.getChoiceOfTwo(input)) {

									switch (input) {
									case "y": {
										i++;
										break;
									}
									case "n": {
										Country basic = new Country(name, area, population);
										vault[vaultStack] = basic;
										vaultStack++;
										System.out.println("Страна "+name+" успешно создана!");
										i = l1.getLab1Menu().length + 1;
									}
									}
									break;
								}

								if (!l1.getChoiceOfTwo(input)) {
									System.out.println("Недопустимый ввод! Только y или n допустимы");
								}

							}

						}

						case 4 -> { //Assigning capital name

							System.out.println(l1.getLab1MenuItem(i));
							String input = sc.nextLine();
							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							}

							try {
								Integer.parseInt(input);
								System.out.println("Недопустимый формат ввода!");
								continue;
							} catch (NumberFormatException e) {
								capitalName = input.toUpperCase();
								i++;
							}
						}

						case 5 -> { //Assigning capital population

							System.out.println(l1.getLab1MenuItem(i));
							String input = sc.nextLine();

							if (input.isEmpty()) {
								System.out.println("Ввод не может быть пустым!");
								continue;
							}

							try {
								capitalPopulation = Long.parseLong(input);
								Country extended = new Country(name, area, population, capitalName, capitalPopulation);
								vault[vaultStack] = extended;
								vaultStack++;
								System.out.println("Страна "+name+" успешно создана!");
								i++;
							} catch (NumberFormatException e) {
								System.out.println("Недопустимый формат ввода!");
								continue;
							}

						}

						}
					}
					
					
					break;
				} //Option 1 border
			
			
			
			case 2-> {
				
				Exit printCycle = new Exit();
				
				while(printCycle.getRunning()) {
					
					System.out.println(mainMenu.getPrintMenu());
					int printChoice = 0;
					String inPrint = sc.nextLine().trim();
					
					
					if(inPrint .trim().isEmpty()) {
						System.out.println("Ввод не может быть пустым!");
					} else {
						try {
							
							int x = Integer.parseInt(inPrint );
							if(vaultStack==0) { 
								System.out.println("Ни одного объекта не создано!");
								printCycle.shutdown();
							} else {
								printChoice = x;

							}
						} catch (NumberFormatException e) {
							System.out.println("Указать можно только 1, 2 или 3!");
							continue;
					}
					}
					
					switch(printChoice) {
					case 1-> {
						for(int count = 0; count<vaultStack;count++) {
						System.out.println(vault[count]);
						printCycle.shutdown();
						}
					}
					case  2-> {
						
						System.out.println("Выберите страну: ");
						for(int count = 0; count<vaultStack;count++) {
							Country display = vault[count];
							System.out.println(1+count+". "+display.getName());
							}
						
						inPrint = sc.nextLine().trim();
						
						if(inPrint .trim().isEmpty()) {
							System.out.println("Ввод не может быть пустым!");
						} else {
							try {
								
								int x = Integer.parseInt(inPrint );
								if(vaultStack==0) { 
									System.out.println("Ни одного объекта не создано!");
									printCycle.shutdown();
								} else {
									printChoice = x;

								}
							} catch (NumberFormatException e) {
								System.out.println("Указать можно только 1, 2 или 3!");
								continue;
						}
						}
						
						
						
					}
					
					
					
					
					}
				}
				
				
			}
			
			
			
			
			case 3-> cycle.shutdown();
			}
			
		}
		
	
	}
}

class Exit implements ExitUtil {
	
	private boolean running = true;
	
	public boolean getRunning() {
		return running;
	}
	
	public boolean shutdown() {
		return running = false;
	}
}

class Create implements CreateUtil {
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

class Menu implements MainMenu {
	private String[] mainMenu = {"1. Create\n2. Print\n3. Exit","1. Печатать всё\n2. Печать плотности населения"};
	public String getMainMenu() {
		return mainMenu[0];
	}
	public String getPrintMenu() {
		return mainMenu[1];
	}
	
	
}
