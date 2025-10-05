package strategies;

import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

import cartes.Attaque;
import cartes.Botte;
import cartes.Carte;
import cartes.Type;
import jeu.Coup;
import jeu.Joueur;

public interface Presse extends Strategie, Priorite {

	Random RANDOM = new Random();
	@Override
	default Set<Coup> trierCoups(Set<Coup> coupsPossibles) {
	    TreeSet<Coup> coupsTries = new TreeSet<>((c1, c2) -> {
	        int res = c1.compareTo(c2); // comparaison naturelle
	        if (res != 0) return res;
	        return comparerCartes(c1.getJoueurCourant(), c1.getCarteJouee(), c2.getCarteJouee()); // second niveau
	    });
	    coupsTries.addAll(coupsPossibles);
	    return coupsTries;
	}

    
    private int comparerCartes(Joueur joueur, Carte carte1, Carte carte2) {
        Integer comparaison = null;

        comparaison = donnerPrioriteLimites(carte1, carte2);
        if (comparaison != null) return comparaison;

        comparaison = donnerPrioriteBornes(carte1, carte2);
        if (comparaison != null) return comparaison;

        Carte carteSommet = joueur.getZoneDeJeu().getBatailles().isEmpty() ? null
                : joueur.getZoneDeJeu().getBatailles().get(0);
        Set<Botte> bottes = joueur.getZoneDeJeu().getBottes();
        if (carteSommet instanceof Attaque attaque) {
            Type typeProbleme = attaque.getType();
            if (bottes.contains(new Botte(typeProbleme))) {
                typeProbleme = Type.FEU;
            }
            comparaison = donnerPrioriteBottes(typeProbleme, carte1, carte2);
            if (comparaison != null) return comparaison;
        }

        comparaison = donnerPrioriteParades(carte1, carte2);
        if (comparaison != null) return comparaison;

        return RANDOM.nextBoolean() ? 1 : -1;
    }
    
}
