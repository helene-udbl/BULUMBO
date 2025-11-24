package entiti;

public class Main {
    public static void main(String[] args) {

        ParcVehicules parc = new ParcVehicules();

        parc.ajouter(new Voiture(1, "Toyota", "Yaris", 2020, 30000, 5));
        parc.ajouter(new Camion(2, "Mercedes", "Actros", 2018, 150000, 18.5));
        parc.ajouter(new Moto(3, "Honda", "CBR", 2021, 8000, 600));
        parc.ajouter(new Velo(4, "BMX", "StreetPro", 2022, 100, "BMX"));

        parc.afficherTout();

        System.out.println("\nRecherche ID = 2 :");
        Vehicule v = parc.rechercher(2);
        if (v != null) v.consulter();

        System.out.println("\nSuppression du véhicule 1...");
        parc.supprimer(1);

        parc.afficherTout();
    }
}