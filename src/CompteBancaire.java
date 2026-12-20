import java.util.ArrayList;

public abstract class CompteBancaire implements Releve {
        private Client titulaire;
        private int numeroCompte;
        protected double solde;
        private boolean compteBloque;
        protected ArrayList<Operation> historiqueOperation = new ArrayList<>();
        public CompteBancaire(Client titulaire, int numeroCompte) {
            this.titulaire = titulaire;
            this.numeroCompte = numeroCompte;
            this.solde = 0;
            this.compteBloque = false;
        }
        public boolean isCompteBloque(){
            return compteBloque ;
        }
        public void bloquer(){
            compteBloque = true;
        }
        public Client getTitulaire() {
            return titulaire;
        }

        public int getNumeroCompte(){
            return numeroCompte;
        }
        public void afficherHistorique(){
            for (int i = 0; i < historiqueOperation.size(); i++ ){
                historiqueOperation.get(i).afficher();
            }
        }
        public double getSolde() {
            return solde;
        }
        public void deposer (double montant) throws CompteBloqueException {
            if (isCompteBloque() == true) {
                throw new CompteBloqueException("Compte bloqué");
            } else {
                if (montant <= 0) {
                    System.out.println("Dépôt refusé, le montant doit être supérieur à 0");
                } else {
                    solde += montant;
                    historiqueOperation.add(new Operation("dépôt", montant));
                }
            }
        }

        public void retirer(double montant) throws SoldeInsuffisantException, CompteBloqueException {
            if (isCompteBloque() == true) {
                throw new CompteBloqueException("Compte bloqué");
            } else {
                if (montant <= 0) {
                    System.out.println("Retrait refusé, le montant doit être supérieur à 0");
                } else if (montant > solde) {
                    throw new SoldeInsuffisantException("Retrait refusé, solde insuffisant");
                } else {
                    solde -= montant;
                    historiqueOperation.add(new Operation("retrait", montant));
                }
            }
        }

        public abstract double calculerFraisMensuels();

        public void afficher() {
            System.out.println("Compte n°" + numeroCompte + " de " + titulaire.getNomClient() + " " + titulaire.getPrenomClient() + ", solde de " + solde + " euros");
        }

        @Override
        public void genererReleve() {
            System.out.println("Relevé du compte n°" + numeroCompte);
            System.out.println("Titulaire " + titulaire.getNomClient() + " " + titulaire.getPrenomClient());
            System.out.println("Solde " + solde + " euros");
            System.out.println("Frais du mois " + calculerFraisMensuels() + " euros");
            System.out.println();
        }
    }