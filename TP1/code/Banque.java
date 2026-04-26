class CompteBancaire {
    protected String numeroCompte;
    protected double solde;

    public CompteBancaire(String num, double solde) {
        this.numeroCompte = num;
        this.solde = solde;
    }

    public void deposer(double montant) {
        solde += montant;
    }

    public void retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
        } else {
            System.out.println("Solde insuffisant pour le compte " + numeroCompte);
        }
    }
}

class CompteEpargne extends CompteBancaire {

    public CompteEpargne(String num, double solde) {
        super(num, solde);
    }

    public void calculerInterets(double taux) {
        // Accès direct au solde car il est 'protected' dans la classe mère
        solde += solde * taux;
    }
}

public class Banque {
    public static void main(String[] args) {
        CompteEpargne c = new CompteEpargne("123-ABC", 1000);

        c.deposer(500);
        c.retirer(200);
        c.calculerInterets(0.05); // Ajoute 5% d'intérêts sur le solde actuel

        System.out.println("Solde final du compte epargne: " + c.solde + " DH");
    }
}