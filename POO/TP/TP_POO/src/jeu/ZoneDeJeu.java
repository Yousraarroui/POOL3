package jeu;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import cartes.Attaque;
import cartes.Bataille;
import cartes.Borne;
import cartes.Botte;
import cartes.Carte;
import cartes.Cartes;
import cartes.DebutLimite;
import cartes.FinLimite;
import cartes.Limite;
import cartes.Parade;
import cartes.Type;

public class ZoneDeJeu {

    private List<Carte> limites;
    private List<Carte> batailles;
    private List<Carte> bornes;
    private Set<Botte> bottes = new HashSet<>();

    public ZoneDeJeu() {
        limites = new ArrayList<>();
        batailles = new ArrayList<>();
        bornes = new ArrayList<>();
    }

    public List<Carte> getLimites() {
        return limites;
    }

    public List<Carte> getBatailles() {
        return batailles;
    }

    public List<Carte> getBornes() {
        return bornes;
    }
    
    public Set<Botte> getBottes() {
		return bottes;
	}
    
    public int donnerLimitationVitesse() {
    	if(estPrioritaire()) {
    		return 200;
    	}
    	if(limites.isEmpty() || limites.get(0) instanceof FinLimite) {
    		return 200;
    	}
    	return 50;
    }
    
    public int donnerKmParcourus() {
    	int somme = 0;
    	for (Carte c : bornes) {
    		if(c instanceof Borne) {
    			somme += ((Borne) c).getKm();
    		}
    	}
    	return somme;
    }
    
    public void deposer(Carte c) {
    	if(c instanceof Borne) {
    		bornes.add(c);
    	}else if(c instanceof FinLimite || c instanceof DebutLimite) {
    		limites.add(0, c);
    	}else if(c instanceof Bataille) {
    		batailles.add(0, c);
    	}else if(c instanceof Botte) {
    		bottes.add((Botte) c);
    	}
    }
    
    public boolean peutAvancer() {
    	if(batailles.isEmpty()) {
    		return estPrioritaire();
    	}
    	Carte sommet = batailles.get(0);
    	
    	if (sommet instanceof Parade && ((Parade) sommet).getType() == Type.FEU) {
    		return true;
    	}
    	
    	if(sommet instanceof Parade && estPrioritaire()) {
    		return true;
    	}
    	
    	if(sommet instanceof Attaque) {
    		Attaque attaque = (Attaque) sommet;
    		if (attaque.getType() == Type.FEU && estPrioritaire()) {
                return true;
            }
    		if(attaque.getType() != Type.FEU && estPrioritaire()) {
    			for(Carte c : bottes) {
    				if(c instanceof Botte && ((Botte) c).getType() == attaque.getType()) {
    					return true;
    				}
    			}
    		}
    	}
    	
    	return false;
    }
    
    private boolean estDepotFeuVertAutorise() {
        if (estPrioritaire()) {
            return false;
        }

        if (batailles.isEmpty()) {
            return true;
        }

        Carte sommet = batailles.get(0);

        if (sommet instanceof Attaque) {
            Type typeAttaque = ((Attaque) sommet).getType();

            if (typeAttaque == Type.FEU) {
                return true; // feu rouge
            }

            // le joueur a une botte contre cette attaque ?
            for (Carte c : bottes) {
                if (c instanceof Botte && ((Botte) c).getType() == typeAttaque) {
                    return true;
                }
            }
        }

        if (sommet instanceof Parade && ((Parade) sommet).getType() != Type.FEU) {
            return true;
        }

        return false;
    }


    
    private boolean estDepotBorneAutorise(Borne borne) {
    	int kmActuels = this.donnerKmParcourus();
    	int limitation = this.donnerLimitationVitesse();

    	return peutAvancer() &&
    			borne.getKm() <= limitation &&
    			kmActuels + borne.getKm() <= 1000;
    }
    
    private boolean estDepotLimiteAutorise(Limite limite) {
        if (limite instanceof DebutLimite) {
            return limites.isEmpty() || limites.get(0) instanceof FinLimite;
        } else if (limite instanceof FinLimite) {
            return !limites.isEmpty() && limites.get(0) instanceof DebutLimite;
        }
        return false;
    }
    
    private boolean estDepotBatailleAutorise(Bataille bataille) {
    	Type type = bataille.getType();
    	
    	for(Carte botte : bottes) {
    		if(botte instanceof Botte & ((Botte)botte).getType() == type) {
    			return false;
    		}
    	}
        if (bataille instanceof Attaque) {
            // Une attaque est autorisée si le joueur n’est pas bloqué (donc peut avancer)
            return peutAvancer();
        } else if (bataille instanceof Parade) {
            Parade parade = (Parade) bataille;

            if (parade.getType() == Type.FEU) {
                return estDepotFeuVertAutorise(); // ✅ Appel à la méthode factorisée
            } else {
                // Autre parade : doit correspondre à une attaque du même type au sommet
                return !batailles.isEmpty() &&
                       batailles.get(0) instanceof Attaque &&
                       ((Attaque) batailles.get(0)).getType() == parade.getType();
            }
        }

        return false;
    }

    
    public boolean estDepotAutorise(Carte carte) {
    	if(carte instanceof Borne) {
    		return estDepotBorneAutorise((Borne) carte);
    	}else if (carte instanceof Limite) {
    		return estDepotLimiteAutorise((Limite) carte);
    	}else if(carte instanceof Bataille) {
    		return estDepotBatailleAutorise((Bataille) carte); 
    	}else if(carte instanceof Botte) {
    		return true;
    	}
    	return false;
    }
    
    public boolean estPrioritaire() {
    	return bottes.contains(Cartes.PRIORITAIRE);
    }

	
    


}
