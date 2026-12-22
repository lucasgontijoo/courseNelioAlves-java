package entities;

public class JuridicPerson extends Person{
    private Integer employeesNumber;

    public JuridicPerson(String name, double currentIncome, int employeesNumber) {
        super(name, currentIncome);
        this.employeesNumber = employeesNumber;
    }

    @Override
    public double taxPayable() {
        if (employeesNumber > 10) {
            return getCurrentIncome() * 0.14;
        } else {
            return getCurrentIncome() * 0.16;
        }
    }
}
