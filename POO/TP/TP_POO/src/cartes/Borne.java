package cartes;

public class Borne extends Carte implements Comparable<Borne>{
	private int km;
	
	public Borne(int km) {
		this.km = km;
	}

	public int getKm() {
		return km;
	}
	
	@Override
	public String toString() {
		return km + "KM";
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    Borne other = (Borne) obj;
	    return this.getKm() == other.getKm();
	}

	@Override
	public int hashCode() {
	    return Integer.hashCode(getKm());
	}

	@Override
    public int compareTo(Borne autre) {
        return Integer.compare(this.km, autre.km);
    }


}
