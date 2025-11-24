package entiti;

public class Camion extends Vehicule {

    private double chargeMax;

    public Camion(int id, String marque, String modele, int annee, double km, double chargeMax) {
        super(id, marque, modele, annee, km);
        this.chargeMax = chargeMax;
    }

    @Override
    public String toString() {
        return "Camion{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", année=" + annee +
                ", km=" + km +
                ", chargeMax=" + chargeMax +
                '}';
    }
}