public class Operation {
    private String typeOperation;
    private double montantOperation;
    public Operation (String typeOperation,double montantOperation){
        this.typeOperation = typeOperation;
        this.montantOperation = montantOperation;
    }
    public void afficher(){
        System.out.println("Votre opération de type " + typeOperation + " d'un montant de " + montantOperation + " euros");
    }
}
