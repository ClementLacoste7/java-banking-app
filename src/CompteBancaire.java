public abstract class CompteBancaire implements Releve {
    private String titulaire;
    private int numeroCompte;
    protected double solde;

    public CompteBancaire(String titulaire, int numeroCompte) {
        this.titulaire = titulaire;
        this.numeroCompte = numeroCompte;
        this.solde = 0;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public int getNumeroCompte(){
        return numeroCompte;
    }

    public double getSolde() {
        return solde;
    }

    public void setTitulaire(String titulaire) {
        if (titulaire == null || titulaire.isEmpty()) {
            System.out.println("Le nom du titulaire ne peut pas être vide");
        } else {
            this.titulaire = titulaire;
        }
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            System.out.println("Dépôt refusé, le montant doit être supérieur à 0");
        } else {
            solde += montant;
        }
    }

    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant <= 0) {
            System.out.println("Retrait refusé, le montant doit être supérieur à 0");
        } else if (montant > solde) {
            throw new SoldeInsuffisantException("Retrait refusé, solde insuffisant");
        } else {
            solde -= montant;
        }
    }

    public abstract double calculerFraisMensuels();

    public void afficher() {
        System.out.println("Compte n°" + numeroCompte + " de " + titulaire + ", solde de " + solde + " euros");
    }

    @Override
    public void genererReleve() {
        System.out.println("Relevé du compte n°" + numeroCompte);
        System.out.println("Titulaire " + titulaire);
        System.out.println("Solde " + solde + " euros");
        System.out.println("Frais du mois " + calculerFraisMensuels() + " euros");
        System.out.println();
    }
}