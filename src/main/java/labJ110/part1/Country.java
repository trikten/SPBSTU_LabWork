package labJ110.part1;

import labJ110.ExceptionHandler;

public class Country {
	private String name;
	private double area;
	private long population;
	private String capitalName;
	private long capitalPopulation;
	ExceptionHandler obj = new ExceptionHandler();

	Country(String name, double area, long population, String capitalName, long capitalPopulation) {
		setName(name);
		setArea(area);
		setPopulation(population);
		setCapital(capitalName, capitalPopulation);
	}

	Country(String name, double area, long population) {
		setName(name);
		setArea(area);
		setPopulation(population);
		setCapital(null, 0);
	}

	public String getName() {
		return name;
	}

	public double getArea() {
		return area;
	}

	public long getPopulation() {
		return population;
	}

	public String getCapitalName() {
		return capitalName;
	}

	public long getCapitalPopulation() {
		return capitalPopulation;
	}

	public void setArea(double area) throws IllegalArgumentException {
		try {
			obj.ifIllegalArgumentException(area);
			this.area = area;
		} catch (IllegalArgumentException e) {
			System.out.println("Площадь должна быть строго больше нуля");
			throw new IllegalArgumentException("");
		}
	}

	public void setPopulation(long population) throws IllegalArgumentException {
		try {
			obj.ifIllegalArgumentException(population);
			this.population = population;
		} catch (IllegalArgumentException e) {
			System.out.println("Население не может быть отрицательным");
			throw new IllegalArgumentException("");
		}
	}

	public void setName(String name) throws IllegalArgumentException {
		try {
			obj.ifIllegalArgumentException(name);
			this.name = name;
		} catch (IllegalArgumentException e) {
			System.out.println("Название страны не может быть пустым");
			throw new IllegalArgumentException("");
		}
	}

	public double getPopulationDensity() {
		obj.ifIllegalState(this.area);
		obj.ifIllegalState(this.population);
		return area / population;
	}

	public void setCapital(String capitalName, long capitalPopulation) {
		try {
			switch (capitalName) {
			case null -> {
				this.capitalName = null;
				this.capitalPopulation = 0;
			}
			case String s -> {
				obj.ifIllegalArgumentException(capitalPopulation);
				this.capitalName = capitalName;
				this.capitalPopulation = capitalPopulation;
			}
			}
		} catch (IllegalArgumentException e) {
			System.out.println("Население столицы не может быть отрицательным");
		}
	}

	public void DensityToDisplay(Country cntr) {
		try {
			System.out.println(cntr.getPopulationDensity());
		} catch (IllegalStateException e) {
			System.out.println("Невозможно вычислить плотность: некорректные данные!");
		}
	}

	@Override
	public String toString() {
		if (this.capitalName == null || this.capitalPopulation <= 0) {
			return this.name + ": " + this.area + " km\262" + "," + " население: " + this.population;
		}
		return this.name + ": " + this.area + " km\262" + "," + " население: " + this.population + "\n" + "Столица: "
				+ this.capitalName + ", " + "население: " + this.capitalPopulation;
	}
}
