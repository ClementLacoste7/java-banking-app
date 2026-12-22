public class CompteCourant extends CompteBancaire {
    public CompteCourant(Client titulaire, int numeroCompte) {
        super(titulaire, numeroCompte);
    }
    public void retirerAuDAB(double montant) throws SoldeInsuffisantException, CompteBloqueException, PlafondDepasseException {
        if (montant > getTitulaire().calculerPlafondRetrait()) {
            throw new PlafondDepasseException("Retrait refusé, plafond de retrait autorisé dépassé");
        } else {
            retirer(montant);
        }
    }
    @Override
    public void retirer(double montant) throws SoldeInsuffisantException, CompteBloqueException {
        if (isCompteBloque() == true) {
            throw new CompteBloqueException("Compte bloqué");
        } else {
            if (montant <= 0) {
                System.out.println("Retrait refusé, le montant doit être supérieur à 0");
            } else if (solde - montant < - getTitulaire().calculerDecouvertAutorise()) {
                throw new SoldeInsuffisantException("Retrait refusé, découvert autorisé dépassé");
            } else {
                solde -= montant;
                historiqueOperation.add(new Operation("retrait", montant));
            }
        }
    }
    @Override
    public double calculerFraisMensuels() {
        return 2;
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Découvert autorisé de " + getTitulaire().calculerDecouvertAutorise() + " euros");
    }
}