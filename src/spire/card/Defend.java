package spire.card;

public class Defend extends SkillCard {
    public Defend() {
        this(false);
    }

    private Defend(boolean upgraded) {
        super("Defend", 1, upgraded ? 8 : 5, upgraded);
    }

    @Override
    public Card upgraded() {
        return new Defend(true);
    }
}
