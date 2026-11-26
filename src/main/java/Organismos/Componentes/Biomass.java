package Organismos.Componentes;

public final class Biomass {
    /// Atributos
    private double amount;
    private final double density;

    /// Constructor
    public Biomass(double amount, double density) {
        this.amount = amount;
        this.density = density;
    }

    /// Métodos
    public Biomass extract(double amount) {
        amount = Math.min(this.amount,amount);
        decrease(amount);
        return new Biomass(amount,density);
    }

    public void increase(double amount) {
        this.amount += amount;
    }

    public void decrease(double amount) {
        this.amount = Math.max(0,this.amount - amount);
    }

    public double amount() {
        return amount;
    }

    public double energy() {
        return energy(amount);
    }

    public double energy(double amount) {
        return amount * density;
    }

    public double density() {
        return density;
    }
}
