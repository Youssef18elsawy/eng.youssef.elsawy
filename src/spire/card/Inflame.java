package spire.card;

import spire.model.Enemy;
import spire.model.Player;
import spire.model.StatusType;

public class Inflame extends PowerCard {
    public Inflame() {
        this(false);
    }

    private Inflame(boolean upgraded) {
        super("Inflame", 1, upgraded);
    }

    private int strengthGain() {
        return upgraded ? 3 : 2;
    }

    @Override
    public void applyEffect(Player player, Enemy enemy) {
        player.addStatus(StatusType.STRENGTH, strengthGain());
    }

    @Override
    protected String effectText() {
        return "Gain " + strengthGain() + " Strength this combat";
    }

    @Override
    public Card upgraded() {
        return new Inflame(true);
    }
}
