package entiti;

public class Moto extends Vehicule {

    private int cylindree;

    public Moto(int id, String marque, String modele, int annee, double km, int cylindree) {
        super(id, marque, modele, annee, km);
        this.cylindree = cylindree;
    }

    @Override
    public String toString() {
        return "Moto{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", année=" + annee +
                ", km=" + km +
                ", cylindrée=" + cylindree +
                '}';
    }
}