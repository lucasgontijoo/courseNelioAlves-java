package entities;

public class Employee {
	private String name;
	protected Integer hours;
	protected Double valuePerHour;
	
	public Employee(String name, Integer hours, Double valuePerHour) {
		this.name = name;
		this.hours = hours;
		this.valuePerHour = valuePerHour;
	}

	public Double payment() {
		return valuePerHour * hours;
	}

	public String getName() {
		return name;
	}

	public Integer getHours() {
		return hours;
	}

	public Double getValuePerHour() {
		return valuePerHour;
	}
	
	public String toString() {
		return name + " - $ " + String.format("%.2f", payment());
	}
}
