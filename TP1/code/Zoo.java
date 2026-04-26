// Classe abstraite de base
abstract class Animal {
    private String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    // Méthode abstraite : chaque sous-classe doit l'implémenter
    public abstract void faireDuBruit();
}

// Sous-classe Mammifere
class Mammifere extends Animal {
    public Mammifere(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " grogne.");
    }
}

// Sous-classe Oiseau
class Oiseau extends Animal {
    public Oiseau(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " chante.");
    }

    public void voler() {
        System.out.println(getNom() + " vole.");
    }
}

// Classe principale pour tester le programme
public class Zoo {
    public static void main(String[] args) {
        // Utilisation du polymorphisme
        Animal tigre = new Mammifere("Tigre");
        Oiseau perroquet = new Oiseau("Perroquet");

        // Appels des méthodes
        tigre.faireDuBruit();      // Affiche : Tigre grogne.
        perroquet.faireDuBruit();  // Affiche : Perroquet chante.
        perroquet.voler();         // Affiche : Perroquet vole.
    }
}