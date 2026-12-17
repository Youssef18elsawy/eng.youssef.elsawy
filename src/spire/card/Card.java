package spire.card;

import spire.model.Enemy;
import spire.model.Player;

/** Base class of every card. */
public abstract class Card {
    private static final int MIN_COST = 0;
    private static final int MAX_COST = 3;

    private final String name;
    private final int cost;
    private final CardType type;
    protected boolean upgraded;

    protected Card(String name, int cost, CardType type, boolean upgraded) {
        if (cost < MIN_COST || cost > MAX_COST) {
            throw new IllegalArgumentException("Card cost must be from 0 to 3: " + cost);
        }
        this.name = name;
        this.cost = cost;
        this.type = type;
        this.upgraded = upgraded;
    }

    public abstract void applyEffect(Player player, Enemy enemy);

    /** Returns a new '+' version. This card is not changed. */
    public abstract Card upgraded();

    /** What the card does, without the name and cost. */
    protected abstract String effectText();

    public String describe() {
        return getName() + " (" + cost + ") - " + effectText();
    }

    /** The name ends with '+' when upgraded, which is also how it is saved. */
    public String getName() {
        return upgraded ? name + "+" : name;
    }

    public int getCost() {
        return cost;
    }

    public CardType getType() {
        return type;
    }

    public boolean isUpgraded() {
        return upgraded;
    }

    @Override
    public String toString() {
        return describe();
    }
}
