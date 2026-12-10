package labJ110.part2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;

		while (flag) { // Application cycle
			Utility util = new Utility();
			Publisher[] vault = new Publisher[5];
			int pubStack = 0;
			Book[] shelf = new Book[5];
			int bookStack = 0;
			int menuChoice = -1;
			String input;

			while (true) { // Menu selection
				System.out.println("1. Crate");
				System.out.println("2. Print");
				System.out.println("3. Exit");
				input = sc.nextLine();

				if (input == null || input.isEmpty()) {
					System.out.println("Повторите ввод");
					continue;
				} else {
					switch (util.ifNumberTest(input)) {
					case 1:
						menuChoice = Integer.parseInt(input);
						if (menuChoice > 3) {
							System.out.println("Неизвестный ввод");
							continue;
						}
						break;
					case 0:
						continue;
					}
				}

				switch (menuChoice) {
				case 1:
					String choice = null;

					while (true) { // Book or Publisher selection
						System.out.println("Какой объект необходимо создать (p/b): ");
						input = sc.nextLine();

						if (input == null || input.isEmpty()) {
							System.out.println("Повторите ввод");
							continue;
						} else {
							switch (util.ifStringTest(input)) {
							case "true":
								if (input.equals("p") || input.equals("b")) {
									choice = input.toLowerCase();
									break;
								}
								System.out.println("Допустим ввод только b или p!");
								continue;
							case "false":
								continue;
							}
							break;
						}
					}

					switch (choice) {
					case "p": {
						String name = null;
						String city = null;

						while (true) { // Assigning Publisher`s name
							System.out.println("Название издателя: ");
							input = sc.nextLine();

							if (input == null || input.isEmpty()) {
								System.out.println("Повторите ввод");
								continue;
							} else {
								switch (util.ifStringTest(input)) {
								case "true":
									name = input.toUpperCase();
									break;
								case "false":
									continue;
								}
								break;
							}
						}

						while (true) { // Assigning Publisher`s city
							System.out.println("Город издателя: ");
							input = sc.nextLine();

							if (input == null || input.isEmpty()) {
								System.out.println("Повторите ввод");
								continue;
							} else {
								switch (util.ifStringTest(input)) {
								case "true":
									city = input.toUpperCase();
									break;
								case "false":
									continue;
								}
							}
							break;
						}

						while (true) { // Creating Publisher object and saving it
							Publisher ob = new Publisher(name, city);
							vault[pubStack] = ob;
							pubStack++;
							System.out.println("Издатель: " + ob + " успешно создан");
							break;
						}

						continue;
					}

					case "b": {
						Publisher publisher = new Publisher("a","b");
						String title = null;
						int year = 0;
						String[] authors = new String[5];
						int authStack = 0;
						String author = null;

						while (true) { // Assigning book title
							System.out.println("Название книги?");
							input = sc.nextLine();

							if (input == null || input.isEmpty()) {
								System.out.println("Повторите ввод");
								continue;
							} else {
								switch (util.ifStringTest(input)) {
								case "true":
									title = input;
									break;
								case "false":
									continue;
								}
								break;
							}
						}

						while (true) { // Assigning book year
							System.out.println("Год выпуска книги?");
							input = sc.nextLine();

							if (input == null || input.isEmpty()) {
								System.out.println("Повторите ввод");
								continue;
							} else {
								switch (util.ifNumberTest(input)) {
								case 1:
									year = Integer.parseInt(input);
									break;
								case 0:
									continue;
								}
							}
							break;
						}

						boolean addMore = true;
						boolean auth = true;
						boolean authCheck = true;
						while (addMore) { // Assigning author(s)
							
							while (authCheck) { // With or without author selection
								System.out.println("У книги есть автор? (y/n)");
								input = sc.nextLine();

								if (input == null || input.isEmpty()) {
									System.out.println("Повторите ввод");
									continue;
								} else {
									switch (util.ifStringTest(input)) {
									case "true":
										
										if (input.toLowerCase().equals("y") || input.toLowerCase().equals("n")) {
											
											switch(input.toLowerCase()) {
											case "y":
												authCheck = false;
												break;
											case "n":
												author = "(нет автора)";
												authCheck = false;
												auth = false;
												addMore = false;
											}
											
										} else { 
											System.out.println("Допустим ввод только y или n!");
											continue;
										}
										
										
									case "false":
										continue;
									}
									break;
								}
							}
							
							while (auth) { // Adding author to stack
								System.out.println("Ведите автора: ");
								input = sc.nextLine();

								if (input == null || input.isEmpty()) {
									System.out.println("Повторите ввод");
									continue;
								} else {
									switch (util.ifStringTest(input)) {
									case "true":
										author = input.toUpperCase();
										authors[authStack] = author;
										authStack++;
										break;
									case "false":
										continue;
									}
									break;
								}
							}

							while (auth) { // Requesting more authors
								System.out.println("Указать ещё одного автора: (y/n) ");
								input = sc.nextLine();
								
								if (input == null || input.isEmpty()) {
									System.out.println("Повторите ввод");
									continue;
								} else {
									switch (util.ifStringTest(input)) {
									case "true":
										if (input.equals("y") || input.equals("n")) {
											
											switch (input) {
											case "y":
												break;
											case "n":
												addMore = false;
												break;
											}

										} else {
											System.out.println("Допустимый ввод - y или n!");
											continue;
										}

										break;
									case "false":

									}
									break;
								}
							}

						}
					
						boolean pubCheck = true;
						boolean creation = true;
						while(true) {//Assigning publisher
							
							if(pubStack==0) {
								pubCheck = false;
								creation = false;
								System.out.println("Ни одного издателя не создано!");
								break;
							} else {
								System.out.println("Доступные издатели: ");
								for (int i = 0; i < pubStack; i++) {//Demonstrate the list of publishers
									System.out.println(i + ". " + vault[i]);
									break;
								}
								System.out.println(" ");
							}
							
							
							
							while (pubCheck) { // Choosing the publisher
								
								
								System.out.println("Какому издательству принадлежит книга?");
								System.out.println("Укажите номер: ");
								input = sc.nextLine();

								if (input == null || input.isEmpty()) {
									System.out.println("Повторите ввод");
									continue;
								} else {
									
									switch (util.ifNumberTest(input)) {
									case 1:
										int pChoice = Integer.parseInt(input);
										if(pChoice>pubStack) {
											System.out.println("Неизвестный издатель");
											continue;
										} else {
											publisher = vault[pChoice];
											break;
										}
										
										
									case 0:
										continue;
									}
								}
								break;
							}
							break;
						}
						
						
						
						while(creation) {//Creating the book object
							
							if(author.equals("(нет автора)")) {
								Book basic = new Book(title, year, publisher);
								shelf[bookStack] = basic;
								bookStack++;
								break;
							} else {
								System.out.println("hit false");
							}
							
							
						}
					
					
					
					
					}
					}

					break;

				case 2:
					System.out.println("Доступные издатели: ");
					for (int i = 0; i < pubStack; i++) {
						System.out.println(i + ". " + vault[i]);
					}
					System.out.println("");
					break;

				case 3:
					flag = false;
					break;
				}
			}
		}
	}
}

class Utility {

    public String ifStringTest(String input) {
        int check;
        try {
            check = Integer.parseInt(input);
            System.out.println("Недопустимый ввод!");
            return "false";
        } catch (NumberFormatException e) {
            return "true";
        }
    }

    public int ifNumberTest(String input) {
        int check;
        try {
            check = Integer.parseInt(input);
            return 1;
        } catch (NumberFormatException e) {
            System.out.println("Недопустимый ввод!");
            return 0;
        }
    }
}