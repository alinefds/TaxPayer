package meu.projeto.entities;

public class Company extends TaxPayer {

    private int numberOfEmployess;

    public Company() {

    }

    public Company(double anualIncome, String name, int numberOfEmployess) {
        super(anualIncome, name);
        this.numberOfEmployess = numberOfEmployess;
    }

    public int getNumberOfEmployess() {
        return numberOfEmployess;
    }

    public void setNumberOfEmployess(int numberOfEmployess) {
        this.numberOfEmployess = numberOfEmployess;
    }

    @Override
    public double tax() {
        if (numberOfEmployess > 10) {
            return getAnnualIncome() * 0.14;
        } else {
            return getAnnualIncome() * 0.16;
        }
    }

}
