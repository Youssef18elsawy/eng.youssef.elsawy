package spire.card;

import spire.model.Enemy;
import spire.model.Player;

/** A card that damages the enemy. */
public abstract class AttackCard extends Card {
    private final int baseDamage;

    protected AttackCard(String name, int cost, int baseDamage, boolean upgraded) {
        super(name, cost, CardType.ATTACK, upgraded);
        this.baseDamage = baseDamage;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    /** Extra damage some attacks add before the normal calculation. */
    protected int bonusDamage(Player player) {
        return 0;
    }

    @Override
    public void applyEffect(Player player, Enemy enemy) {
        int damage = player.calculateDamage(baseDamage + bonusDamage(player), enemy);
        enemy.takeDamage(damage);
    }

    @Override
    protected String effectText() {
        return "Deal " + baseDamage + " damage";
    }
}
