package utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;

public class GestionCartes {
	
	private static Random random = new Random();

	public GestionCartes() {
		
		
	}
	
	// a 1. méthode extraire directement sur la liste
	public static <T> T extraire(List<T> liste) {
		if(liste.isEmpty()) {
			throw new IllegalArgumentException("La liste est vide !");
		}
		int index = random.nextInt(liste.size());
		return liste.remove(index);
	}
	
	// a 2. méthode extraire avec ListIterator
	public static <T> T extraire2(List<T> liste) {
		if (liste.isEmpty()) {
			throw new IllegalArgumentException("La liste est vide !");
		}
		int index = random.nextInt(liste.size());
		ListIterator<T> it = liste.listIterator(0);
		T r = null;
		
		for(int i = 0; i <= index; i++) {
			r = it.next();
		}
		it.remove();
		return r;
	}
	
	// b. mélanger
	public static <T> List<T> mélanger(List<T> liste) {
		List<T> resultat = new ArrayList<>();
		
		while(!liste.isEmpty()) {
			T element = extraire(liste);
			resultat.add(element);
		}
		return resultat;
	}
	
	// c. verifierMelange
	public static <T> boolean verifierMelange(List<T> liste1, List<T> liste2) {
		if(liste1.size() != liste2.size()) {
			return false;
		}
		
		for(T element : liste1) {
			int freq1 = Collections.frequency(liste1, element);
			int freq2 = Collections.frequency(liste1, element);
			if(freq1 != freq2) {
				return false;
			}
		}
		return true;
	}
	
	// d. rassembler
	public static <T> List<T> rassembler(List<T> liste){
		List <T> copie = new ArrayList<>(liste);
		List <T> res = new ArrayList<>();

		while(!copie.isEmpty()) {
			T courant = copie.get(0);
			int freq = Collections.frequency(copie, courant);
			
			for(int i = 0; i < freq; i++) {
				res.add(courant);
			}
			
			copie.removeIf(e -> e.equals(courant));
		}
		return res;
	}
	
	// e.verifierRassemblement
	public static <T> boolean verifierRassemblement(List<T> liste) {
		if(liste.isEmpty()) return true;
		
		ListIterator<T> it1 = liste.listIterator();
		T precedent = it1.next();
		
		while(it1.hasNext()) {
			T courant = it1.next();
			
			if(!courant.equals(precedent)) {
				ListIterator<T> it2 = liste.listIterator(it1.nextIndex());
				while(it2.hasNext()) {
					if(it2.next().equals(precedent)) {
						return false;
					}
				}
				precedent = courant;
			}
		}
		
		return true;
	}
}
