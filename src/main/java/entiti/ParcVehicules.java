package entiti;

import java.util.ArrayList;

public class ParcVehicules {

    private ArrayList<Vehicule> liste;

    public ParcVehicules() {
        this.liste = new ArrayList<>();
    }

    public void ajouter(Vehicule v) {
        liste.add(v);
    }

    public void supprimer(int id) {
        liste.removeIf(v -> v.id == id);
    }

    public Vehicule rechercher(int id) {
        return liste.stream().filter(v -> v.id == id).findFirst().orElse(null);
    }

    public void afficherTout() {
        liste.forEach(Vehicule::consulter);
    }
}