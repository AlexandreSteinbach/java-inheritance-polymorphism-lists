package entities;

public class Individual extends TaxPayer {

    private Double healthExpenditures;

    public Individual() {
        super();
    }

    public Individual(String name, Double anualIncome, Double healthExpenditures) {
        super(name, anualIncome);
        this.healthExpenditures = healthExpenditures;
    }

    public Double getHealthExpenditures() {
        return healthExpenditures;
    }

    public void setHealthExpenditures(Double healthExpenditures) {
        this.healthExpenditures = healthExpenditures;
    }

    @Override
    public Double tax() {
        double basicTax = 0.0;
        if (super.getAnnualIncome() < 20000.00) {
            basicTax = super.getAnnualIncome() * 0.15;
        } else {
            basicTax = super.getAnnualIncome() * 0.25;
        }
        return basicTax - healthExpenditures * 0.5;
    }
}
