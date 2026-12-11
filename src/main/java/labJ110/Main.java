package labJ110;
import labJ110.part1.Country;
import java.util.Scanner;
public class Main {
	
	public static void main(String[] args) {
		final int arraySize = 1;
		Menu mainMenu = new Menu();
		Create l1 = new Create();
		Print p1 = new Print();
		Exit cycle = new Exit();
		Scanner sc = new Scanner(System.in);
		Country[] vault = new Country[arraySize];
		int vaultStack = 0;
		
		while(cycle.getRunning()) {//Main cycle
			
			System.out.println(mainMenu.getMainMenu());
			
			int menuChoice = 0;
				
			String inValue = sc.nextLine().trim();
			
			
			if(inValue.trim().isEmpty()) {
				System.out.println("Ввод не может быть пустым!");
			} else {
				try {
					
					int x = Integer.parseInt(inValue);
					if(x==1 && vaultStack==arraySize) { 
						System.out.println("Храниище объектов заполнено!");
						continue;
					} else {
						menuChoice = x;
					}
				} catch (NumberFormatException e) {
					System.out.println("Указать можно только 1, 2 или 3!");
					continue;
			}
			}
			
			
			
			
			switch(menuChoice) {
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
				
				
				boolean active = true;
				while(active) {
					
					p1.getLab1Print();
					int menuChoice2 = 0;
					String inValue2 = sc.nextLine().trim();
					
					if(inValue2.trim().isEmpty()) {
						System.out.println("Ввод не может быть пустым!");
					} else {
						try {
							menuChoice2 = Integer.parseInt(inValue2);
						} catch (NumberFormatException e) {
							System.out.println("Указать можно только 1, 2!");
							continue;
					}
					}
					
					
					switch(menuChoice2) {
					
					case 1-> {
						
						if(vaultStack==0) {
							System.out.println("Ни одной страны не было создано!");
						} else {
							for(int count = 0; count<vaultStack;count++) {
								System.out.println(vault[count]);
							}
						}
						break;
					} 
					case 2-> {}
					} 
					active = false;
				}
				
				
				
			}
			
			
			
			
			case 3-> cycle.shutdown();
			}
			
		}
		
	}

}
