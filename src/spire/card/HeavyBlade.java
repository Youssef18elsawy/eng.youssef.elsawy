package spire.card;

import spire.model.Player;
import spire.model.StatusType;

/** Strength counts three times for this attack. */
public class HeavyBlade extends AttackCard {
    private static final int STRENGTH_MULTIPLIER = 3;

    public HeavyBlade() {
        this(false);
    }

    private HeavyBlade(boolean upgraded) {
        super("Heavy Blade", 2, upgraded ? 18 : 14, upgraded);
    }

    @Override
    protected int bonusDamage(Player player) {
        // calculateDamage already adds Strength once, so add the other two here.
        return (STRENGTH_MULTIPLIER - 1) * player.getStatus(StatusType.STRENGTH);
    }

    @Override
    protected String effectText() {
        return super.effectText() + ", Strength x" + STRENGTH_MULTIPLIER;
    }

    @Override
    public Card upgraded() {
        return new HeavyBlade(true);
    }
}
