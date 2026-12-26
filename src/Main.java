public class Main {
    public static void main(String[] args) {
        Banque flouz = new Banque();
        Client paolo = new Client("Moute","Paolo", 1500, 1 );
        Client bob = new Client("Kiri","Bob", 800, 2 );
        Client peter = new Client("Jean","Peter", 2500, 3 );
        CompteCourant paoloCourant = new CompteCourant(paolo, 1);
        CompteCourant bobCourant = new CompteCourant(bob, 2);
        CompteCourant peterCourant = new CompteCourant(peter, 3);
        LivretA paoloLivretA = new LivretA(paolo, 4);
        LivretA bobLivretA = new LivretA(bob, 5);
        LivretA peterLivretA = new LivretA(peter, 6);
        flouz.ajouterClient(peter);
        flouz.ajouterClient(paolo);
        flouz.ajouterClient(bob);
        flouz.ajouterCompte(peterCourant);
        flouz.ajouterCompte(peterLivretA);
        flouz.ajouterCompte(paoloCourant);
        flouz.ajouterCompte(paoloLivretA);
        flouz.ajouterCompte(bobCourant);
        flouz.ajouterCompte(bobLivretA);
        peter.ajouterCompte(peterCourant);
        peter.ajouterCompte(peterLivretA);
        paolo.ajouterCompte(paoloCourant);
        paolo.ajouterCompte(paoloLivretA);
        bob.ajouterCompte(bobCourant);
        bob.ajouterCompte(bobLivretA);
        try {
            peterCourant.deposer(200);
            paoloLivretA.deposer(300);
            bobCourant.deposer(30);
        } catch (CompteBloqueException e) {
            System.out.println(e.getMessage());
        }

    }
}