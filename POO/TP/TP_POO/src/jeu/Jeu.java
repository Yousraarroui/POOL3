package jeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import cartes.Carte;
import cartes.JeuDeCartes;

public class Jeu {
	private Sabot sabot;
	private List<Joueur> joueurs;
	private Iterator<Joueur> iterateurJoueurs;
	
	public Jeu() {
		JeuDeCartes jeuDeCartes = new JeuDeCartes();
		Carte[] tableauCartes = jeuDeCartes.donnerCartes();
		
		List<Carte> listesCartes = new ArrayList<>();
		Collections.addAll(listesCartes, tableauCartes);
		
		Collections.shuffle(listesCartes);
		Carte[] cartesMelangees = listesCartes.toArray(new Carte[0]);
		sabot = new Sabot(cartesMelangees);
		
		joueurs = new ArrayList<>();
	}
	
	public Sabot getSabot() {
		return sabot;
	}

	public List<Joueur> getJoueurs() {
		return joueurs;
	}
	
	public void inscrire(Joueur... nouveauxJoueurs) {
		Collections.addAll(joueurs, nouveauxJoueurs);
		iterateurJoueurs = joueurs.iterator();
	}
	
	public void distribuerCartes() {
		final int NBCARTES = 6;
		
		for(int i = 0; i < NBCARTES; i++) {
			for(Joueur j : joueurs) {
				Carte c = sabot.piocher();
				if(c != null) {
					j.donner(c);
				}else {
					System.err.println("Le sabot ne contient pas assez de cartes !");
				}
			}
		}
	}
	
	public String jouerTour(Joueur joueur) {
		Carte cartePiochee = joueur.prendreCarte(sabot);
		
		Set<Joueur> participants = new HashSet<>(joueurs);
		Coup coup = joueur.choisirCoup(participants);
		joueur.retirerDeLaMain(coup.getCarteJouee());
		
		if(coup.getJoueurCible() == null) {
			sabot.ajouterCarte(coup.getCarteJouee());
		}else {
			coup.getJoueurCible().deposer(coup.getCarteJouee());
		}
		
		return "Le joueur " + joueur.getNom() + " a pioché " + cartePiochee + "\n"
        + "Il a dans sa main : " + joueur.getMain().getCartes() + "\n"
        + joueur.getNom() + " " + coup.toString();
	}
	
	public Joueur donnerJoueurSuivant() {
		if(!iterateurJoueurs.hasNext()) {
			iterateurJoueurs = joueurs.iterator();
		}
		return iterateurJoueurs.next();
	}
	
	public String lancer() {
	    StringBuilder trace = new StringBuilder();

	    while (!sabot.estVide()) {
	        Joueur joueur = donnerJoueurSuivant();
	        trace.append(jouerTour(joueur)).append("\n");
	        if(joueur.donnerKmParcourus() >= 1000) {
	        	break;
	        }
	    }
	    trace.append("\nClassement final :\n");
	    List<Joueur> classement = classement();
	    for(int i = 0; i < classement.size(); i++) {
	    	trace.append((i + 1)).append(". ").append(classement.get(i).getNom()).append(" - ").append(classement.get(i).donnerKmParcourus()).append(" km\n");
	    }
	    
	    trace.append("\nVaiqueur : ").append(classement.get(0).getNom());
	    return trace.toString();
	}

	public List<Joueur> classement(){
		TreeSet<Joueur> classement = new TreeSet<>();
		classement.addAll(joueurs);
		return new ArrayList<>(classement);
	}
	

}
