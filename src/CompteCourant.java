import java.util.ArrayList;

public class CompteCourant extends CompteBancaire {
    private double decouvertAutorise;

    public CompteCourant(Client titulaire, int numeroCompte, double decouvertAutorise) {
        super(titulaire, numeroCompte);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retirer(double montant) throws SoldeInsuffisantException, CompteBloqueException {
        if (isCompteBloque() == true) {
            throw new CompteBloqueException("Compte bloqué");
        } else {
            if (montant <= 0) {
                System.out.println("Retrait refusé, le montant doit être supérieur à 0");
            } else if (solde - montant < -decouvertAutorise) {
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
        System.out.println("Découvert autorisé de " + decouvertAutorise + " euros");
    }
}