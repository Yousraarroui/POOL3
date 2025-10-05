package strategies;

import jeu.Coup;
import java.util.Set;
import java.util.Random;
import java.util.TreeSet;

public interface Strategie {

	default Set<Coup> trierCoups(Set<Coup> coups) {
	    Random rand = new Random();
	    Set<Coup> sorted = new TreeSet<>((c1, c2) -> {
	        if (c1.equals(c2)) return 0;
	        return rand.nextBoolean() ? -1 : 1;
	    });
	    sorted.addAll(coups);
	    return sorted;
	}


    Coup selectionnerCoup(Set<Coup> coups);
    Coup selectionnerDefausse(Set<Coup> coups);
}
