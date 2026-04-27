package ma.ehei.gi4.model;

public class Remise {

    private double montantMin;
    private double montantMax;
    private double taux;

    public Remise(double montantMin, double montantMax, double taux) {
        this.montantMin = montantMin;
        this.montantMax = montantMax;
        this.taux = taux;
    }

    public double getMontantMin() { return montantMin; }
    public double getMontantMax() { return montantMax; }
    public double getTaux() { return taux; }
}