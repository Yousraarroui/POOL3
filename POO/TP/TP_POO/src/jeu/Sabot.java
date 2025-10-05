package jeu;

import cartes.Carte;
import java.util.Iterator;
import java.util.ConcurrentModificationException;
import java.lang.IllegalStateException;

public class Sabot implements Iterable<Carte>{
	private Carte[] cartes;
	private int nbCartes;
	private int modCount = 0;
	
	public Sabot(Carte[] cartes) {
		this.cartes = cartes;
		this.nbCartes = cartes.length;
	}
	
	public boolean estVide() {
		return cartes.length < 0;
	}
	
	public void ajouterCarte(Carte c) {
		if(nbCartes >= cartes.length) {
			throw new IllegalStateException("Sabot plein");
		}
		cartes[nbCartes] = c;
		nbCartes++;
		modCount++;
	}
	
	public Carte piocher() {
		Iterator<Carte> it = this.iterator();
		if(it.hasNext()) {
			Carte c = it.next();
			it.remove();
			return c;
		}
		return null;
	}
	
	@Override
	public Iterator<Carte> iterator() {
		return new SabotIterator();
	}

	private class SabotIterator implements Iterator<Carte>{
		private int index = 0;
		private boolean canRemove = false;
		private int expectedModCount = modCount;
		
		@Override
		public boolean hasNext() {
			return index < nbCartes;
		}

		@Override
		public Carte next() {
			if(expectedModCount != modCount) {
				throw new ConcurrentModificationException();
			}
			if(!hasNext()) {
				throw new IllegalStateException("Plus de carte");
			}
			canRemove = true;
			return cartes[index++];
		}
		
		@Override
		public void remove() {
			if(!canRemove) {
				throw new IllegalStateException("next() non appelé");
			}
			if(modCount != expectedModCount) {
				throw new ConcurrentModificationException();
			}
			for(int i = index -1; i < nbCartes -1; i++) {
				cartes[i] = cartes[i+1];
			}
			cartes[nbCartes -1] = null;
			nbCartes--;
			modCount++;
			index--;
			canRemove = false;
			expectedModCount++;
		}
	}
}
