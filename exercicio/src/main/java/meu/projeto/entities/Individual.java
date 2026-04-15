package meu.projeto.entities;

public class Individual extends TaxPayer {

    private double healthExpenditures;

    public Individual() {

    }

    public Individual(double anualIncome, String name, double healthExpenditures) {
        super(anualIncome, name);
        this.healthExpenditures = healthExpenditures;
    }

    public double getHealthExpenditures() {
        return healthExpenditures;
    }

    public void setHealthExpenditures(double healthExpenditures) {
        this.healthExpenditures = healthExpenditures;
    }

    @Override
    public double tax() {

        double basicTax;

        if (getAnnualIncome() < 20000.0) {
            basicTax = getAnnualIncome() * 0.15;
        } else {
            basicTax = getAnnualIncome() * 0.25;
        }

        basicTax -= healthExpenditures * 0.5;

        return Math.max(0.0, basicTax);
    }

}
