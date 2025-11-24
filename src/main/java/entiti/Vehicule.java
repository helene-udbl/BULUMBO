package entiti;

public abstract class Vehicule {

    protected int id;
    protected String marque;
    protected String modele;
    protected int annee;
    protected double km;

    public Vehicule(int id, String marque, String modele, int annee, double km) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.km = km;
    }

    public void consulter() {
        System.out.println(this.toString());
    }

    public void modifier(double newKm) {
        this.km = newKm;
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", annee=" + annee +
                ", km=" + km +
                '}';
    }
}