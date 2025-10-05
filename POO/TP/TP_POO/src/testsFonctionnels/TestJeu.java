package testsFonctionnels;

import java.util.Set;

import jeu.Coup;
import jeu.Jeu;
import jeu.Joueur;
import jeu.ZoneDeJeu;
import strategies.Presse;
import strategies.Strategie;

public class TestJeu {
	
	public static void main(String[] args) {
		Jeu jeu = new Jeu();
		
		Joueur jack = new Joueur(new ZoneDeJeu(), "Jack");
		Joueur bill = new Joueur(new ZoneDeJeu(), "Bill");
		Joueur luffy = new Joueur(new ZoneDeJeu(), "Luffy");
		
		// Définir les stratégies
        jack.setStrategie(new Strategie() {
        	
        	 @Override
             public Set<Coup> trierCoups(Set<Coup> coups) {
                 return coups;
             }
        	
			@Override
			public Coup selectionnerCoup(Set<Coup> coups) {
				return coups.iterator().next();
			}

			@Override
			public Coup selectionnerDefausse(Set<Coup> coups) {
				return coups.iterator().next();
		}}); // stratégie par défaut (classe anonyme)
        
        bill.setStrategie(new Strategie() {
        	
        	@Override
            public Set<Coup> trierCoups(Set<Coup> coups) {
                return coups;
            }
        	
			@Override
			public Coup selectionnerCoup(Set<Coup> coups) {
				return coups.iterator().next();
			}
			
			@Override
			public Coup selectionnerDefausse(Set<Coup> coups) {
				return coups.iterator().next();
		}}); // stratégie par défaut
        
        luffy.setStrategie(new Presse() {
            @Override
            public Set<Coup> trierCoups(Set<Coup> coups) {
                Set<Coup> coupsTries = new java.util.TreeSet<>();
                coupsTries.addAll(coups);
                return coupsTries;
            }

            @Override
            public Coup selectionnerCoup(Set<Coup> coups) {
                return trierCoups(coups).iterator().next();
            }

            @Override
            public Coup selectionnerDefausse(Set<Coup> coups) {
                Set<Coup> tries = trierCoups(coups);
                return tries.stream().skip(tries.size() - 1).findFirst().get(); // le "plus mauvais"
            }
        });
        
		jeu.inscrire(jack,bill,luffy);
		
		jeu.distribuerCartes();
		
		String resultat = jeu.lancer();
		
		System.out.println(resultat);
	}

}
