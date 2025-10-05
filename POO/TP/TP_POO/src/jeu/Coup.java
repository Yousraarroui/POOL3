package jeu;


import cartes.Attaque;
import cartes.Carte;
import cartes.DebutLimite;

public class Coup implements Comparable<Coup>{
	private Joueur joueurCourant;
	private Carte carteJouee;
	private Joueur joueurCible;
	
	public Coup(Joueur joueurCourant, Carte carteJouee, Joueur joueurCible) {
		this.joueurCourant = joueurCourant;
		this.carteJouee = carteJouee;
		this.joueurCible = joueurCible;
	}

	public Joueur getJoueurCourant() {
		return joueurCourant;
	}

	public Carte getCarteJouee() {
		return carteJouee;
	}

	public Joueur getJoueurCible() {
		return joueurCible;
	}
	
	public boolean estValide() {
	    // Cas : carte null ou joueur courant null → pas valide
	    if (carteJouee == null || joueurCourant == null) {
	        return false;
	    }

	    // Cas 1 : carte d'attaque ou limitation
	    if (carteJouee instanceof Attaque || carteJouee instanceof DebutLimite) {
	        return joueurCible != null && !joueurCourant.equals(joueurCible);
	    }

	    // Cas 2 : autres types de cartes → uniquement sur soi-même
	    return joueurCible == null || joueurCourant.equals(joueurCible);
	}
	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (o == null || getClass() != o.getClass()) return false;

	    Coup coup = (Coup) o;

	    return joueurCourant.equals(coup.joueurCourant)
	        && carteJouee.equals(coup.carteJouee)
	        && (joueurCible == null ? coup.joueurCible == null : joueurCible.equals(coup.joueurCible));
	}

	@Override
	public int hashCode() {
	    int result = joueurCourant.hashCode();
	    result = 31 * result + carteJouee.hashCode();
	    result = 31 * result + (joueurCible != null ? joueurCible.hashCode() : 0);
	    return result;
	}

	@Override
	public String toString() {
	    if (joueurCible == null) {
	        return "défausse la carte " + carteJouee;
	    } else {
	        return "dépose la carte " + carteJouee + " dans la zone de jeu de " + joueurCible.getNom();
	    }
	}
	
	@Override
	public int compareTo(Coup autre) {
	    Joueur cible1 = this.joueurCible;
	    Joueur cible2 = autre.joueurCible;

	    // Cas 1 : même type de coup dans la même zone
	    if (joueurCourant.equals(cible1) && joueurCourant.equals(cible2)) {
	        return 0;
	    }

	    // Cas 2 : deux défausses (cibles nulles)
	    if (cible1 == null && cible2 == null) {
	        return 0;
	    }

	    // Cas 3 : ce coup est joué sur soi, l’autre pas
	    if (joueurCourant.equals(cible1) && !joueurCourant.equals(cible2)) {
	        return -1;
	    }

	    // Cas 4 : l’autre coup est joué sur soi, ce n’est pas le cas du premier
	    if (!joueurCourant.equals(cible1) && joueurCourant.equals(cible2)) {
	        return 1;
	    }

	    // Cas 5 : comparaison entre les cibles si ni l’un ni l’autre ne sont joués sur soi
	    if (cible1 != null && cible2 != null) {
	        return cible1.compareTo(cible2);
	    }

	    // Cas 6 : si une seule est défausse (null), elle est considérée comme la moins prioritaire
	    if (cible1 == null) {
	        return 1;
	    }
	    if (cible2 == null) {
	        return -1;
	    }

	    return 0;
	}






	

}
