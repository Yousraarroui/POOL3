package cartes;

public enum Type {
	ACCIDENT("Accident","Reparations", "As du volant"),
	ESSENCE("Panne d'essence", "Bidon d'ssence", "Citerne"),
	CREVAISON("Crevaison","Roue de secours", "Increvable"),
	FEU("Feu rouge","Feu vert","Prioritaire");
	
	private final String nomAttaque;
	private final String nomParade;
	private final String nomBotte;
	
	private Type(String nomAttaque, String nomParade, String nomBotte) {
		this.nomAttaque = nomAttaque;
		this.nomParade = nomParade;
		this.nomBotte = nomBotte;
	}

	public String getNomAttaque() {
		return nomAttaque;
	}

	public String getNomParade() {
		return nomParade;
	}

	public String getNomBotte() {
		return nomBotte;
	}
}
