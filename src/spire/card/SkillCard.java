package spire.card;

import spire.model.Enemy;
import spire.model.Player;

/** A card that gives the player Block. */
public abstract class SkillCard extends Card {
    private final int baseBlock;

    protected SkillCard(String name, int cost, int baseBlock, boolean upgraded) {
        super(name, cost, CardType.SKILL, upgraded);
        this.baseBlock = baseBlock;
    }

    @Override
    public void applyEffect(Player player, Enemy enemy) {
        player.addBlock(baseBlock);
    }

    @Override
    protected String effectText() {
        return "Gain " + baseBlock + " Block";
    }
}
