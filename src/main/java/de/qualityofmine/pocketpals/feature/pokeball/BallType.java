package de.qualityofmine.pocketpals.feature.pokeball;

/**
 * Die Stufen des Balls. Pokéball, Superball und Hyperball fangen Tiere, jede Stufe mit einer höheren Grundchance.
 * Der Händlerball fängt nur Dorfbewohner, und das immer.
 */
public enum BallType {
	POKEBALL("pokeball", 0.35, Prey.ANIMALS),
	SUPERBALL("superball", 0.50, Prey.ANIMALS),
	HYPERBALL("hyperball", 0.70, Prey.ANIMALS),
	TRADER_BALL("trader_ball", 1.0, Prey.VILLAGERS);

	/** Was ein Ball fangen kann. */
	public enum Prey {
		ANIMALS, VILLAGERS
	}

	private final String id;
	private final double baseChance;
	private final Prey prey;

	BallType(final String id, final double baseChance, final Prey prey) {
		this.id = id;
		this.baseChance = baseChance;
		this.prey = prey;
	}

	/** Kennung des leeren Balls. Der volle Ball heißt zusätzlich {@code _filled}. */
	public String id() {
		return id;
	}

	/** Grundchance auf den Fang. Bei 1,0 gelingt er immer, ohne Wackeln ins Ungewisse. */
	public double baseChance() {
		return baseChance;
	}

	/** Gelingt der Fang mit diesem Ball immer? */
	public boolean alwaysCatches() {
		return baseChance >= 1.0;
	}

	public Prey prey() {
		return prey;
	}
}
