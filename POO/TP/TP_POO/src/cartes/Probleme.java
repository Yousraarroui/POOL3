package cartes;

public abstract class Probleme extends Carte implements Comparable<Probleme>{
	private Type type;
	
	protected Probleme(Type type) {
		this.type = type;
	}
	

	public Type getType() {
		return type;
	}
	
	@Override
    public int compareTo(Probleme autre) {
        return this.type.compareTo(autre.type);
    }
}
