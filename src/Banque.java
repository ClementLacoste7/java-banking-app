import java.util.HashMap;

public class Banque {
    private HashMap<Integer, CompteBancaire> comptes = new HashMap<>();
    private HashMap<Integer, Client> clients = new HashMap<>();
    public void ajouterCompte(CompteBancaire compte) {
        if (comptes.containsKey(compte.getNumeroCompte())) {
            throw new IllegalArgumentException("Numéro de compte déjà existant");
        }
        comptes.put(compte.getNumeroCompte(), compte);
    }
    public void ajouterClient(Client client){
        if (clients.containsKey(client.getNumeroClient())){
            throw new IllegalArgumentException("Numéro de client déjà existant");
        }
        clients.put(client.getNumeroClient(), client);
    }

    public CompteBancaire trouverCompte(int numero) throws CompteIntrouvableException {
        if (comptes.containsKey(numero)) {
            return comptes.get(numero);
        } else {
            throw new CompteIntrouvableException("Compte introuvable");
        }
    }
    public Client trouverClient(int numeroClient) throws ClientIntrouvableException {
        if (clients.containsKey(numeroClient)) {
            return clients.get(numeroClient);
        } else {
            throw new ClientIntrouvableException("Client introuvable");
        }
    }

    public void virement(int numeroSource, int numeroDestination, double montant) throws CompteIntrouvableException, SoldeInsuffisantException, CompteBloqueException{
        CompteBancaire compteSource = trouverCompte(numeroSource);
        CompteBancaire compteDestination = trouverCompte(numeroDestination);
        compteSource.retirer(montant);
        compteDestination.deposer(montant);
    }
}
