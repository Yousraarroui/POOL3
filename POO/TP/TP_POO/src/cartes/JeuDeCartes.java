package cartes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JeuDeCartes {
	
	private Map<Carte, Integer> configurations;

	
	public JeuDeCartes() {
	    configurations = new HashMap<>();
	    configurations.put(new Borne(25), 10);
	    configurations.put(new Borne(50), 10);
	    configurations.put(new Borne(75), 10);
	    configurations.put(new Borne(100), 12);
	    configurations.put(new Borne(200), 4);
	    configurations.put(new Parade(Type.FEU), 14);
	    configurations.put(new FinLimite(), 6);
	    configurations.put(new Parade(Type.ESSENCE), 6);
	    configurations.put(new Parade(Type.CREVAISON), 6);
	    configurations.put(new Parade(Type.ACCIDENT), 6);
	    configurations.put(new Attaque(Type.FEU), 5);
	    configurations.put(new DebutLimite(), 4);
	    configurations.put(new Attaque(Type.ESSENCE), 3);
	    configurations.put(new Attaque(Type.CREVAISON), 3);
	    configurations.put(new Attaque(Type.ACCIDENT), 3);
	    configurations.put(new Botte(Type.FEU), 1);
	    configurations.put(new Botte(Type.ESSENCE), 1);
	    configurations.put(new Botte(Type.CREVAISON), 1);
	    configurations.put(new Botte(Type.ACCIDENT), 1);
	}

	
	public String affichageJeuDeCartes() {
	    StringBuilder sb = new StringBuilder("JEU :\n");
	    for (Map.Entry<Carte, Integer> entry : configurations.entrySet()) {
	        sb.append(entry.getValue()).append(" x ").append(entry.getKey()).append("\n");
	    }
	    return sb.toString();
	}

	
	public Carte[] donnerCartes() {
	    List<Carte> cartes = new ArrayList<>();
	    for (Map.Entry<Carte, Integer> entry : configurations.entrySet()) {
	        for (int i = 0; i < entry.getValue(); i++) {
	            cartes.add(entry.getKey());
	        }
	    }
	    return cartes.toArray(new Carte[0]);
	}

	
	public boolean checkCount() {
	    Carte[] jeu = donnerCartes();
	    boolean ok = true;

	    for (Map.Entry<Carte, Integer> entry : configurations.entrySet()) {
	        Carte c = entry.getKey();
	        int expected = entry.getValue();
	        int count = 0;

	        for (Carte carte : jeu) {
	            if (carte.equals(c)) {
	                count++;
	            }
	        }

	        if (count != expected) {
	            System.out.println("Erreur : carte " + c + " a " + count + " exemplaires au lieu de " + expected);
	            ok = false;
	        }
	    }
	    return ok;
	}


}
