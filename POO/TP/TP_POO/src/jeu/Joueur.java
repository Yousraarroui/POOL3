package jeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import cartes.Botte;
import cartes.Carte;
import strategies.Strategie;

public class Joueur implements Comparable<Joueur>{
	private ZoneDeJeu zoneDeJeu;
	private String nom;
	private MainJoueur main;
	private Strategie strategie = new Strategie() {
	    @Override
	    public Set<Coup> trierCoups(Set<Coup> coups) {
	        List<Coup> liste = new ArrayList<>(coups);
	        Collections.shuffle(liste);
	        return new LinkedHashSet<>(liste);
	    }

	    @Override
	    public Coup selectionnerCoup(Set<Coup> coups) {
	        return trierCoups(coups).iterator().next();
	    }

	    @Override
	    public Coup selectionnerDefausse(Set<Coup> coups) {
	        return trierCoups(coups).iterator().next();
	    }
	};


	public Joueur(ZoneDeJeu zoneDeJeu, String nom) {
		this.zoneDeJeu = zoneDeJeu;
		this.nom = nom;
		this.main = new MainJoueur();
	}

	@Override
	public String toString() {
	    return nom + " (" + zoneDeJeu.donnerKmParcourus() + " km)";
	}
	
	public ZoneDeJeu getZoneDeJeu() {
		return zoneDeJeu;
	}

	public String getNom() {
		return nom;
	}
	
	public MainJoueur getMain() {
		return main;
	}
	
	public void setStrategie(Strategie strategie) {
	    this.strategie = strategie;
	}
	
	@Override
	public int compareTo(Joueur autre) {
	    int kmThis = this.zoneDeJeu.donnerKmParcourus();
	    int kmAutre = autre.zoneDeJeu.donnerKmParcourus();

	    if (kmThis != kmAutre) {
	        return Integer.compare(kmThis, kmAutre); // ordre croissant
	    }

	    return this.nom.compareTo(autre.nom); // en cas d’égalité
	}

	@Override
	public boolean equals(Object o) {
		if(o != null && getClass() == o.getClass()) {
			Joueur j = (Joueur) o;
			return nom.equals(j.nom);
		}
		return false;
	}
	
	public void donner(Carte carte) {
		main.prendre(carte);
	}
	
	public Carte prendreCarte(Sabot sabot) {
		Carte carte = sabot.piocher();
		if(carte != null) {
			donner(carte);
		}
		return carte;
	}
	
	public int donnerKmParcourus() {
	    return zoneDeJeu.donnerKmParcourus();
	}
	
	public void deposer(Carte c) {
	    zoneDeJeu.deposer(c);
	}

	public boolean estDepotAutorise(Carte carte) {
	    return zoneDeJeu.estDepotAutorise(carte);
	}

	public Set<Coup> coupsPossibles(Set<Joueur> participants) {
	    Set<Coup> coups = new HashSet<>();
	    
	    for (Carte carte : main.getCartes()) {  // suppose que getCartes() renvoie la liste des cartes en main
	        for (Joueur cible : participants) {
	            Coup coup = new Coup(this, carte, cible);
	            if (coup.estValide()) {
	                coups.add(coup);
	            }
	        }
	        
	        // Cas où la carte est remise dans le sabot (pas de cible)
	        Coup coupSansCible = new Coup(this, carte, null);
	        if (coupSansCible.estValide()) {
	            coups.add(coupSansCible);
	        }
	    }

	    return coups;
	}
	
	public Set<Coup> coupsDefausse() {
		
		Set<Coup> defausses = new HashSet<>();
		
		for(Carte c : main.getCartes()) {
			Coup coup = new Coup(this, c, null);
			defausses.add(coup);
		}
		return defausses;
	}
	
	public void retirerDeLaMain(Carte carte) {
		main.jouer(carte);
	}
	
	public Coup choisirCoup(Set<Joueur> participants) {
	    Set<Coup> coupsPossibles = coupsPossibles(participants);
	    if (!coupsPossibles.isEmpty()) {
	        return strategie.selectionnerCoup(coupsPossibles);
	    }
	    return strategie.selectionnerDefausse(coupsDefausse());
	}
    
    public String afficherEtatJoueur() {
    	Set<Botte> botteDuJoueur = zoneDeJeu.getBottes();
    	
    	boolean presenceLimitationDeVitesse = zoneDeJeu.donnerLimitationVitesse() == 50;
    	
    	Carte sommet = zoneDeJeu.getBatailles().isEmpty() ? null : zoneDeJeu.getBatailles().get(0);
    	
    	List<Carte> contenuMain = main.getCartes();
    	
    	return "Bottes : " + botteDuJoueur +
    	           "\nLimitation de vitesse : " + presenceLimitationDeVitesse +
    	           "\nSommet bataille : " + sommet +
    	           "\nMain : " + contenuMain;
    }

}
