package spire.card;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Creates cards by name, for rewards and for loading a saved deck. */
public class CardFactory {
    private static final String[] NAMES = {"Strike", "Defend", "Heavy Blade", "Inflame"};
    private static final Random RANDOM = new Random();

    private CardFactory() {
    }

    public static Card create(String name) {
        boolean upgraded = name.endsWith("+");
        String baseName = upgraded ? name.substring(0, name.length() - 1) : name;
        Card card;
        switch (baseName) {
            case "Strike":
                card = new Strike();
                break;
            case "Defend":
                card = new Defend();
                break;
            case "Heavy Blade":
                card = new HeavyBlade();
                break;
            case "Inflame":
                card = new Inflame();
                break;
            default:
                throw new IllegalArgumentException("Unknown card: " + name);
        }
        return upgraded ? card.upgraded() : card;
    }

    /** Picks n random cards. The same card can appear more than once. */
    public static List<Card> randomRewardCards(int n) {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            cards.add(create(NAMES[RANDOM.nextInt(NAMES.length)]));
        }
        return cards;
    }
}
