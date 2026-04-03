package tps;

public class Banque {
    private String nom;
    private CompteBancaire[] comptes;  
    private int nbActuels;              
    
    
    public Banque(String nom, int capaciteMax) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capaciteMax];
        this.nbActuels = 0;
    }
    
    
    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
            System.out.println("Compte N°" + c.getNumero() + " ajouté à la banque " + nom);
        } else {
            System.out.println("Impossible d'ajouter le compte: La banque est pleine !");
        }
    }
    
    
    public void afficherTous() {
      
        if (nbActuels == 0) {
            System.out.println("Aucun compte dans cette banque.");
        } else {
            for (int i = 0; i < nbActuels; i++) {
                System.out.println(comptes[i].afficher());
            }
        }

    }
    
    public String getNom() {
        return nom;
    }
    
    public int getNbActuels() {
        return nbActuels;
    }
}