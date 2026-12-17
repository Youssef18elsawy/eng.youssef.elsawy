package spire.card;

/** A card whose effect lasts for the rest of the combat. */
public abstract class PowerCard extends Card {
    protected PowerCard(String name, int cost, boolean upgraded) {
        super(name, cost, CardType.POWER, upgraded);
    }
}
