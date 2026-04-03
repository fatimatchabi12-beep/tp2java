package tps;

public class TestBanque {
    public static void main(String[] args) {
    	
        Banque marocBank = new Banque("MarocBank", 1500);
        
       
        
        CompteBancaire c1 = new CompteBancaire("Ali", 10000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 5000, 300);
        CompteBancaire c3 = new CompteBancaire("Karim", 2000, 200);
        
       
        System.out.println(c1.afficher());
        System.out.println(c2.afficher());
        System.out.println(c3.afficher());
        
       
        
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);
        
     
     
        c1.deposer(2000);
        
       
     
        c1.retirer(15000); 
        
       
      
        c1.retirer(1000);   
        
        
      
        c2.virementVers(c3, 2000);
        
      
        marocBank.afficherTous();
        
       

        System.out.println("--- Compte c2 ---");
        double soldeApresInteret = c2.calculerSoldeAvecInterets();
        double soldeAvecBonus = c2.calculerSoldeAvecInterets(0.015);
        
        
        System.out.println("Nombre total de comptes créés: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel: " + (CompteBancaire.getTauxInteret() * 100) + "%");
    }
}