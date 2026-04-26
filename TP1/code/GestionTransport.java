abstract class Vehicule {
    private String marque;
    private String modele;
    private int annee;

    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
    }

    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int getAnnee() { return annee; }

    public void demarrer() {
        System.out.println("Le véhicule démarre.");
    }

    public abstract void afficherDetails();
}

class Voiture extends Vehicule {
    private int nombreDePortes;

    public Voiture(String marque, String modele, int annee, int portes) {
        super(marque, modele, annee);
        this.nombreDePortes = portes;
    }

    @Override
    public void afficherDetails() {
        demarrer();
        System.out.println("Voiture: " + getMarque() + " " + getModele() + " (" + nombreDePortes + " portes)");
    }
}

class Camion extends Vehicule {
    private double capacite;

    public Camion(String marque, String modele, int annee, double capacite) {
        super(marque, modele, annee);
        this.capacite = capacite;
    }

    @Override
    public void afficherDetails() {
        demarrer();
        System.out.println("Camion: " + getMarque() + " capacité: " + capacite + " tonnes.");
    }
}

class Moto extends Vehicule {
    private String typeGuidon;

    public Moto(String marque, String modele, int annee, String typeGuidon) {
        super(marque, modele, annee);
        this.typeGuidon = typeGuidon;
    }

    @Override
    public void afficherDetails() {
        demarrer();
        System.out.println("Moto: " + getMarque() + " guidon: " + typeGuidon);
    }
}

public class GestionTransport {
    public static void main(String[] args) {
        Vehicule v1 = new Voiture("Toyota", "Corolla", 2021, 4);
        Vehicule v2 = new Camion("Volvo", "FMX", 2019, 12.5);
        Vehicule v3 = new Moto("Yamaha", "R1", 2022, "Sport");

        v1.afficherDetails();
        v2.afficherDetails();
        v3.afficherDetails();
    }
}