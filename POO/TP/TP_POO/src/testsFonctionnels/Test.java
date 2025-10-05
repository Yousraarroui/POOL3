package testsFonctionnels;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import cartes.Type;
import jeu.Joueur;
import jeu.ZoneDeJeu;
import cartes.Attaque;
import cartes.Carte;
import cartes.Parade;

public class Test {

	public Test() {
		// TODO Auto-generated constructor stub
	}
	public static void main(String[] args) {
		List<String> noms = new ArrayList<>();
		Set<String> nom = new HashSet<>();
		Set<String> no = new TreeSet<>();
		Map<String, Integer> scores = new TreeMap<>();
		Map<String, Integer> score = new HashMap<>();
		
		noms.add("Zoe");
		noms.add("Alice");
		noms.add("Bob");
		
		Collections.sort(noms);
		System.out.println(noms);
		
		nom.add("Zoe");
		nom.add("Alice");
		nom.add("Bob");
		
		System.out.println(nom);
		
		no.add("Zoe");
		no.add("Bob");
		no.add("Alice");
		
		System.out.println(no);
		
		scores.put("Zoe", 10);
		scores.put("ALice", 10);
		scores.put("Bob", 15);
		
		System.out.println(scores);
		
		score.put("Zoe", 10);
		score.put("Alice", 10);
		score.put("Bob", 15);
		
		System.out.println(score);
		
		Joueur asterix = new Joueur(new ZoneDeJeu() ,"astérix");
		//Joueur obelix = new Joueur(new ZoneDeJeu() , "obelix");
		Joueur asterix2 = new Joueur(new ZoneDeJeu(), "astérix");
		
		System.out.println(asterix.equals(asterix2));
		System.out.println(asterix.compareTo(asterix2));
		
		Carte c1 = new Attaque(Type.FEU);
		Carte c2 = new Parade(Type.FEU);
		
		System.out.println(c1.equals(c2));
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		
		
		
		
	}

}
