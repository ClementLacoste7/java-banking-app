public class LivretA extends CompteBancaire {
    private double taux;

    public LivretA(Client titulaire, int numeroCompte) {
        super(titulaire, numeroCompte);
        taux = 0.027;
    }

    public void appliquerInterets() throws CompteBloqueException {
        double interets = solde * taux;
        deposer(interets);
    }

    @Override
    public double calculerFraisMensuels() {
        return 0;
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Taux d'intérêt de " + (taux * 100) + " %");
    }
}