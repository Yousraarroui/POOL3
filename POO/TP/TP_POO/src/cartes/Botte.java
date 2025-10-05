package cartes;

public class Botte extends Probleme {

	public Botte(Type type) {
		super(type);
	}
	
	@Override
	public String toString() {
		return getType().getNomBotte();
	}
	
	@Override
	public boolean equals(Object obj) {
	    if(obj != null && getClass() == obj.getClass()) {
	    	Botte b = (Botte) obj;
	    	return this.getType() == b.getType();
	    }
	    return false;
	}

	@Override
	public int hashCode() {
	    return 31 * this.getType().hashCode();
	}


}
