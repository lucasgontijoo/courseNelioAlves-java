package entities;

public abstract class Person {
    private String name;
    private Double currentIncome;

    public Person() {}

    public Person(String name, double currentIncome) {
        this.name = name;
        this.currentIncome = currentIncome;
    }

    public abstract double taxPayable();

    public Double getCurrentIncome() {
        return currentIncome;
    }

    public String toString() {
        return name + ": $ " + String.format("%.2f", taxPayable());
    }

}
