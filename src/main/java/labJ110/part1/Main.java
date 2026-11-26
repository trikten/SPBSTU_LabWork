package labJ110.part1;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		Country[] list = new Country[5];
		int stk = 0;
		while (flag) {
			try {
				System.out.println("1. Create");
				System.out.println("2. Print");
				System.out.println("3. Exit");
				// Menu selection
				int choice;
				while (true) {
					// isEmpty test
					String input = sc.nextLine().trim();
					if (input.isEmpty()) {
						System.out.println("Введите 1, 2 или 3");
						continue;
					}
					// isGibberish test
					try {
						choice = Integer.parseInt(input);
						break;
					} catch (NumberFormatException e) {
						System.out.println("Повторите ввод!");
					}
				}

				switch (choice) {
				// Case 1 - Object creation
				case 1 -> {
					// ---Basic country variables---
					String name = null;
					double area = 1;
					long population = 1;
					// ---Set name---
					while (true) {
						int check;
						System.out.println("Введите название страны: ");
						String testName = sc.nextLine().trim();
						try {
							Country test = new Country(testName, area, population);
							// ---ifNumber test---
							try {
								check = Integer.parseInt(testName);
								System.out.println("Цифра/Число не могут быть названием");
								continue;
							} catch (NumberFormatException e) {
								name = testName.toUpperCase();
								break;
							}
						} catch (IllegalArgumentException e) {
						}
					}
					// ---Set area---
					while (true) {
						System.out.println("Введите площадь (км²): ");
						// isEmpty test
						String input = sc.nextLine().trim();
						if (input.isEmpty()) {
							System.out.println("Площадь не может быть пустой!");
							continue;
						}
						// isGibberish test + class exceptions
						try {
							area = Double.parseDouble(input);
							try {
								Country test = new Country(name, area, population);
								break;
							} catch (IllegalArgumentException e) {
							}
						} catch (NumberFormatException e) {
							System.out.println("Площадь указывается числом!");
						}
					}
					// ---Set population---
					while (true) {
						System.out.println("Введите население: ");
						// isEmpty test
						String input = sc.nextLine().trim();
						if (input.isEmpty()) {
							System.out.println("Население не может быть пустым!");
							continue;
						}
						// isGibberish test + class exceptions
						try {
							population = Long.parseLong(input);
							try {
								Country test = new Country(name, area, population);
								break;
							} catch (IllegalArgumentException e) {
							}
						} catch (NumberFormatException e) {
							System.out.println("Население указывается числом!");
						}
					}
					// ---Extending Object---
					System.out.println("Есть ли столица? (y/n):");
					String ifCapital;
					while (true) {
						// isEmpty test
						String input = sc.nextLine().trim().toLowerCase();
						if (input.isEmpty()) {
							System.out.println("Введите y или n");
							continue;
						}
						// ifYorN test
						if (input.equals("y") || input.equals("n")) {
							ifCapital = input;
							break;
						} else {
							System.out.println("Недопустимый ввод! Повторите попытку");
						}
					}

					switch (ifCapital) {
					// ---Basic country creation---
					case "n": {
						Country basic = new Country(name, area, population);
						list[stk] = basic;
						stk++;
						System.out.println("Страна добавлена:" + "[" + name + "]");
						break;
					}
					case "y": {
						// ---Set capital name---
						String capitalName = " ";
						long capitalPopulation = 1;
						while (true) {
							int check;
							System.out.println("Введите название столицы: ");
							// ---isEmpty test---
							String input = sc.nextLine().trim();
							if (input.isEmpty()) {
								System.out.println("Название столицы не может быть пустым!");
								continue;
							}
							// ---ifNumber test---
							try {
								Country test = new Country(name, area, population, capitalName, capitalPopulation);
								try {
									check = Integer.parseInt(input);
									System.out.println("Цифра/Число не могут быть названием");
									continue;
								} catch (NumberFormatException e) {
									capitalName = input.toUpperCase();
									break;
								}
							} catch (IllegalArgumentException e) {
							}
						}
						while (true) {
							System.out.println("Введите население столицы: ");
							String input = sc.nextLine().trim();
							// isEmpty test
							if (input.isEmpty()) {
								System.out.println("Население столицы не может быть пустым!");
								continue;
							}
							// isGibberish test + class exceptions
							try {
								capitalPopulation = Long.parseLong(input);
								try {
									Country test = new Country(name, area, population, capitalName, capitalPopulation);
									break;
								} catch (IllegalArgumentException e) {
								}
							} catch (NumberFormatException e) {
								System.out.println("Население столицы указывается числом!");
							}
						}
						// ---Extended country creation---
						Country extended = new Country(name, area, population, capitalName, capitalPopulation);
						list[stk] = extended;
						stk++;
						System.out.println("Страна добавлена:" + "[" + name + "]");
						break;
					}
					}
				}
				case 2 -> {
					printAll(list);
				}
				case 3 -> flag = false;
				}
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Стек объектов переполнен! Создание невозможно");
				continue;
			}
		}
	}
	public static void printAll(Country list[]) {
		for (Country Countries : list) {
			if(Countries == null) {}
			else {System.out.println(Countries);}
		}
	}
}
