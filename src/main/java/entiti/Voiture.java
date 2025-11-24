package entiti;

public class Voiture extends Vehicule {

    private int nbPortes;

    public Voiture(int id, String marque, String modele, int annee, double km, int nbPortes) {
        super(id, marque, modele, annee, km);
        this.nbPortes = nbPortes;
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", année=" + annee +
                ", km=" + km +
                ", nbPortes=" + nbPortes +
                '}';
    }
}