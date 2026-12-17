package spire.deck;

import java.util.ArrayList;
import java.util.List;
import spire.card.Card;
import spire.card.CardFactory;
import spire.model.Enemy;
import spire.model.Player;
import spire.model.StatusType;

/** Run main() to check the cards and the deck. */
public class DeckTest {
    public static void main(String[] args) {
        testPiles();
        testCards();
        System.out.println("All card and deck tests passed.");
    }

    private static void testPiles() {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            cards.add(CardFactory.create("Strike"));
        }
        DeckManager deck = new DeckManager(cards);
        deck.drawCards(5);
        deck.discardHand();
        deck.drawCards(5);
        check(deck.getDrawPileSize() == 0, "draw pile should be empty");
        deck.discardHand();
        deck.drawCards(5);
        check(deck.getHand().size() == 5, "reshuffle should give 5 cards");
        deck.playCard(0);
        int total = deck.getDrawPileSize() + deck.getHand().size() + deck.getDiscardPileSize();
        check(total == 10, "there should always be 10 cards");
    }

    private static void testCards() {
        check(damageOf("Strike+", 0) == 9, "Strike+ should deal 9");
        check(damageOf("Heavy Blade", 2) == 20, "Heavy Blade with 2 Strength should deal 20");
        check(CardFactory.create("Strike+").isUpgraded(), "factory should upgrade");
        Card defend = CardFactory.create("Defend");
        check(!defend.isUpgraded() && defend.upgraded().isUpgraded(), "upgrade returns a new card");
    }

    private static int damageOf(String cardName, int strength) {
        Player player = new Player();
        Enemy enemy = new Enemy();
        player.addStatus(StatusType.STRENGTH, strength);
        CardFactory.create(cardName).applyEffect(player, enemy);
        return enemy.getDamageTaken();
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
