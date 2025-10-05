package cartes;

public class Parade extends Bataille {

	public Parade(Type type) {
		super(type);
	}
	
	@Override
	public String toString() {
		return getType().getNomParade();
	}
	
	@Override
	public boolean equals(Object obj) {
	    if(obj != null && getClass() == obj.getClass()) {
	    	Parade p = (Parade) obj;
	    	return this.getType() == p.getType();
	    }
	    return false;
	}

	@Override
	public int hashCode() {
	    return 31 * this.getType().hashCode();
	}


}
