package entiti;

public class Velo extends Vehicule {

    private String typeVelo;

    public Velo(int id, String marque, String modele, int annee, double km, String typeVelo) {
        super(id, marque, modele, annee, km);
        this.typeVelo = typeVelo;
    }

    @Override
    public String toString() {
        return "Velo{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", année=" + annee +
                ", km=" + km +
                ", typeVelo='" + typeVelo + '\'' +
                '}';
    }
}