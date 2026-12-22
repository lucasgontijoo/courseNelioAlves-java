package entities;

public class NaturalPerson extends Person{
    private Double expensesHealth;

    public NaturalPerson(String name, double currentIncome, double expensesHealth) {
        super(name, currentIncome);
        this.expensesHealth = expensesHealth;
    }

    @Override
    public double taxPayable() {
        if(getCurrentIncome()<20000.00) {
            return (0.15*getCurrentIncome()) - (expensesHealth/2);
        } else {
            return (0.25*getCurrentIncome()) - (expensesHealth/2);
        }
    };
}
