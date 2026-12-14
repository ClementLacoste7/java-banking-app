import java.util.*;
public class Client {
    private String nomClient;
    private String prenomClient;
    private double revenuMensuel;
    private int numeroClient;
    private ArrayList<CompteBancaire> listeCompteClient = new ArrayList<>();
    public Client(String nomClient, String prenomClient, double revenuMensuel,int numeroClient) {
        this.nomClient = nomClient;
        this.prenomClient = prenomClient;
        this.revenuMensuel = revenuMensuel;
        this.numeroClient = numeroClient;
    }
    public void ajouterCompte(CompteBancaire compte) {
        listeCompteClient.add(compte);
    }
    public double calculerDecouvertAutorise(){
        if (revenuMensuel <= 0 ){
            return 0;
        }else if(revenuMensuel > 0 && revenuMensuel < 1200){
            return 50;
        }else if(revenuMensuel >= 1200 && revenuMensuel < 1500){
            return 100;
        }else if(revenuMensuel >= 1500 && revenuMensuel < 2000){
            return 200;
        }else {
            return 300;
        }
    }
    public double calculerPlafondRetrait(){
        if (revenuMensuel <= 0 ){
            return 200;
        }else if(revenuMensuel > 0 && revenuMensuel < 1200){
            return 250;
        }else if(revenuMensuel >= 1200 && revenuMensuel < 1500){
            return 350;
        }else if(revenuMensuel >= 1500 && revenuMensuel < 2000){
            return 400;
        }else {
            return 450;
        }
    }
    public String getNomClient(){
        return nomClient;
    }
    public String getPrenomClient(){
        return prenomClient;
    }
    public double getRevenuMensuel(){
        return revenuMensuel;
    }
    public int getNumeroClient(){
        return numeroClient;
    }
    public ArrayList<CompteBancaire> getListeCompteClient(){
        return listeCompteClient;
    }
}
