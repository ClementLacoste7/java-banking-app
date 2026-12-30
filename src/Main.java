import java.util.*;
public class Main {
    public static void main(String[] args) {
        Banque flouz = new Banque();
        Client paolo = new Client("Moute", "Paolo", 1500, 1);
        Client bob = new Client("Kiri", "Bob", 800, 2);
        Client peter = new Client("Jean", "Peter", 2500, 3);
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
        int choix;
        Scanner lecteur = new Scanner(System.in);
        Client utilisateur = null;
        while (utilisateur == null) {
            System.out.println("Qui êtes-vous ?");
            String authentification = lecteur.nextLine().toLowerCase();
            if (authentification.equals("peter")) {
                utilisateur = peter;
            } else if (authentification.equals("paolo")) {
                utilisateur = paolo;
            } else if (authentification.equals("bob")) {
                utilisateur = bob;
            } else {
                System.out.println("Client inconnu");
            }
        }
            do {
                System.out.println("Bienvenue dans votre application bancaire");
                System.out.println("1. Compte Courant");
                System.out.println("2. Livret A");
                System.out.println("3. Virement");
                System.out.println("4. Retrait en espèces");
                System.out.println("5. Quitter l'application");
                choix = lecteur.nextInt();
                switch (choix) {
                    case 1 -> {
                        if (utilisateur == peter) {
                            peterCourant.afficher();
                        } else if (utilisateur == paolo) {
                            paoloCourant.afficher();
                        }else if (utilisateur == bob) {
                            bobCourant.afficher();
                        }
                    }
                    case 2 -> {
                        if (utilisateur == peter) {
                            peterLivretA.afficher();
                        } else if (utilisateur == paolo) {
                            paoloLivretA.afficher();
                        }else if (utilisateur == bob) {
                            bobLivretA.afficher();
                        }
                    }
                    case 3 ->{
                        if (utilisateur == peter) {
                            int numeroSource = peterCourant.getNumeroCompte();
                            System.out.println("Veuillez saisir le numéro de compte du destinataire");
                            int numeroDestination = lecteur.nextInt();
                            System.out.println("Veuillez saisir le montant");
                            double montant = lecteur.nextDouble();
                            try {
                                flouz.virement(numeroSource, numeroDestination, montant);
                            }catch (CompteIntrouvableException e){
                                System.out.println(e.getMessage());
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                        } else if (utilisateur == paolo) {
                            int numeroSource = paoloCourant.getNumeroCompte();
                            System.out.println("Veuillez saisir le numéro de compte du destinataire");
                            int numeroDestination = lecteur.nextInt();
                            System.out.println("Veuillez saisir le montant");
                            double montant = lecteur.nextDouble();
                            try {
                                flouz.virement(numeroSource, numeroDestination, montant);
                            }catch (CompteIntrouvableException e){
                                System.out.println(e.getMessage());
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                        }else if (utilisateur == bob) {
                            int numeroSource = bobCourant.getNumeroCompte();
                            System.out.println("Veuillez saisir le numéro de compte du destinataire");
                            int numeroDestination = lecteur.nextInt();
                            System.out.println("Veuillez saisir le montant");
                            double montant = lecteur.nextDouble();
                            try {
                                flouz.virement(numeroSource, numeroDestination, montant);
                            }catch (CompteIntrouvableException e){
                                System.out.println(e.getMessage());
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                        }
                    }

                    case 4 ->{
                        if (utilisateur == peter) {
                            System.out.println("Veuillez saisir le montant que vous souhaitez retirer");
                            double montant = lecteur.nextDouble();
                            try {
                                peterCourant.retirerAuDAB(montant);
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                            catch ( PlafondDepasseException e){
                                System.out.println(e.getMessage());
                            }
                        }
                        if (utilisateur == paolo) {
                            System.out.println("Veuillez saisir le montant que vous souhaitez retirer");
                            double montant = lecteur.nextDouble();
                            try {
                                paoloCourant.retirerAuDAB(montant);
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                            catch ( PlafondDepasseException e){
                                System.out.println(e.getMessage());
                            }
                        }
                        if (utilisateur == bob) {
                            System.out.println("Veuillez saisir le montant que vous souhaitez retirer");
                            double montant = lecteur.nextDouble();
                            try {
                                bobCourant.retirerAuDAB(montant);
                            }catch (CompteBloqueException e){
                                System.out.println(e.getMessage());
                            }
                            catch (SoldeInsuffisantException e){
                                System.out.println(e.getMessage());
                            }
                            catch ( PlafondDepasseException e){
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    case 5 -> System.out.println("Vous quittez le programme");
                    default -> System.out.println("Choix inconnu");
                }
            } while (choix != 5);
            lecteur.close();


        }
    }