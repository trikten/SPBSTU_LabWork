package labJ110.part1;


public class Country {
	private String name;
	private double area;
	private long population; 
	private String capitalName; 
	private long capitalPopulation;
	
	public Country(String name, double area, long population, String capitalName, long capitalPopulation) {
		setName(name);
		setArea(area);
		setPopulation(population);
		setCapital(capitalName, capitalPopulation);
	}
	
	public Country(String name, double area, long population) {
		setName(name);
		setArea(area);
		setPopulation(population);
		setCapital(null, 0);
	}
	
	
	public double getPopulationDensity() {
		
		if(population<=0 ||area<=0) {
			throw new IllegalStateException("Невозможно вычислить плотность: некорректные данные");
		} else {
			return population/area; 
		}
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
	
	public void setName(String name) {
		if(name==null || name.trim().isEmpty()) { //Check if empty or null
			throw new IllegalArgumentException("Название страны не может быть пустым!");
		} else {this.name=name;}
	}
	
	public void setArea(double area) {
		if(area<=0) { 
			throw new IllegalArgumentException("Площадь должна быть строго больше нуля!");
		} else {this.area=area;}
	}
	
	public void setPopulation(long population) {
		if(population<0) { //Check if <0
			throw new IllegalArgumentException("Население не может быть отрицательным!");
		} else {this.population=population;}
	}
	
	public void setCapital(String capitalName, long capitalPopulation) {
		
		if(capitalName==null) { 
			this.capitalName = null;
			this.capitalPopulation = 0;
		} else {
			String validate = (capitalPopulation<0) ? "less":"greater"; //Check if <0
			switch(validate) {
			case "less": throw new IllegalArgumentException("Население не может быть отрицательным!");
			case "greater": 
			{
				this.capitalName = capitalName;
				this.capitalPopulation = capitalPopulation;
			}
			}
		}
	}
	
	
	@Override
	public String toString() {
		if(capitalName!=null & capitalPopulation>0) 
		{
			String text = "["+name+"]: "+area+" км², "+"население: "+""+population+" человек\n"
					+"Столица: "+capitalName+", "+"население: "+capitalPopulation+" человек";
			return text;
		} else return "["+name+"]: "+area+" км², "+"население: "+population+" человек";
		
	} 
}
