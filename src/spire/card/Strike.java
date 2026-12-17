package spire.card;

public class Strike extends AttackCard {
    public Strike() {
        this(false);
    }

    private Strike(boolean upgraded) {
        super("Strike", 1, upgraded ? 9 : 6, upgraded);
    }

    @Override
    public Card upgraded() {
        return new Strike(true);
    }
}
