package cartes;

public class Attaque extends Bataille {

	public Attaque(Type type) {
		super(type);
	}
	
	public String toString() {
		return getType().getNomAttaque();
	}
	
	@Override
	public boolean equals(Object obj) {
	    if(obj != null && getClass() == obj.getClass()) {
	    	Attaque a = (Attaque) obj;
	    	return this.getType() == a.getType();
	    }
	    return false;
	}

	@Override
	public int hashCode() {
	    return 31 * this.getType().hashCode();
	}

}
