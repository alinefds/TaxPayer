package meu.projeto.entities;

public abstract class TaxPayer {

    private String name;
    private double annualIncome;

    public TaxPayer() {

    }

    public TaxPayer(double anualIncome, String name) {
        this.annualIncome = anualIncome;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(double anualIncome) {
        this.annualIncome = anualIncome;
    }

    public abstract double tax();

}
