package tps;

public class CompteBancaire {
		private int numero;
		private String titulaire;
		private double solde;
		private double decouvertAutorise;
		private static int nbComptes=0;
		private static double tauxInteret=0.03;
		
		
		public CompteBancaire() {
			this.solde=00.0;
			this.titulaire="";
			this.decouvertAutorise=0.00;
			this.numero=++nbComptes;
			
		}

	    public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {
	        this.numero = ++nbComptes;  
	        this.titulaire = titulaire;
	        this.solde = solde;
	        this.decouvertAutorise = decouvertAutorise;
	    }
		public void setSolde(double solde) {
		
			this.solde=solde;
		}
		public double getSolde() {
			return this.solde;
		}
		public void setTitulaire(String titulaire) {
		    if (titulaire != null && !titulaire.isEmpty()) {
		        this.titulaire = titulaire;
		    } else {
		        System.out.println("Erreur: Le nom du titulaire ne peut pas être vide !");
		    }
		}
		public String  getTitulaire() {
			return this.titulaire;
		}
		public void setDecouverteAutorise(double decouverteAutorise) {
			if(decouverteAutorise>=0)
			this.decouvertAutorise=decouverteAutorise;
			else {
				System.out.println("decouverte est negative !!!");
			}
		}
		public double getDecouverteAutorise() {
			return this.decouvertAutorise;
		}
		public void setNumero(int numero) {
			this.numero=numero;
		}
		public int getNumero() {
			return this.numero;
		}
		public static double getTauxInteret() {
			return tauxInteret;
		}
		public static void setTauxInteret(double taux) {
			tauxInteret=taux;
		}
		public static int getNbComptes() {
			return nbComptes;
		}
		public String afficher() {
			return "le compte revient a M. "+ this.titulaire + " avec un numero de "+ this.numero + "et a un solde de :" +this.solde
					 + "avec une decouverte autorise de " +this.decouvertAutorise;
		}
		public void deposer(double montant) {
			if(montant>0) {
				this.solde+=montant;
				System.out.println("depot effectuee");
			}
			else {
				System.out.println("Montant de depot invalide ");
			}
			}
		
		
		 public void retirer(double montant) {
		        if (montant <= 0) {
		            System.out.println("Retrait refusé: Montant invalide !");
		            return;
		        }
		        if (solde - montant >= -decouvertAutorise) {
		            solde -= montant;
		            System.out.println("Retrait effectue  ");
		        } else {
		            System.out.println("Retrait refusé ! Découvert autorisé dépassé.");
		            
		        }
		 }
		 
		 
		        public void virementVers(CompteBancaire destinataire, double montant) {
		            if (montant <= 0) {
		                System.out.println("Virement refusé: Montant invalide !");
		                return;
		            }
		            if (this.solde - montant >= -this.decouvertAutorise) {
		                this.retirer(montant);      
		                destinataire.deposer(montant); 
		                System.out.println("Virement  effectué.");
		            } else {
		                System.out.println("Virement refusé: Solde insuffisant sur le compte source !");
		            }
		        }
		        public double calculerSoldeAvecInterets() {
		            double nouveauSolde = solde + (solde * tauxInteret);
		            System.out.println("Solde actuel: " + solde + " MAD | Après intérêts (" + (tauxInteret * 100) + "%): " + nouveauSolde );
		            return nouveauSolde;
		        }
		        public double calculerSoldeAvecInterets(double bonus) {
		            double tauxTotal = tauxInteret + bonus;
		            double nouveauSolde = solde + (solde * tauxTotal);
		            System.out.println("Solde actuel: " + solde + " MAD | Après intérêts (" + (tauxTotal * 100) + "% avec bonus " + (bonus * 100) + "%): " + nouveauSolde );
		            return nouveauSolde;
		        }
		        
		        }


