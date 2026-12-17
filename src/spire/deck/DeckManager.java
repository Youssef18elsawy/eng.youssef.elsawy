package spire.deck;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import spire.card.Card;

/** Handles the draw pile, hand and discard pile during one combat. */
public class DeckManager {
    private final Deque<Card> drawPile = new ArrayDeque<>();
    private final List<Card> hand = new ArrayList<>();
    private final List<Card> discardPile = new ArrayList<>();

    public DeckManager(List<Card> deck) {
        List<Card> shuffled = new ArrayList<>(deck);
        Collections.shuffle(shuffled);
        drawPile.addAll(shuffled);
    }

    public void drawCards(int n) {
        for (int i = 0; i < n; i++) {
            if (drawPile.isEmpty()) {
                reshuffle();
            }
            if (drawPile.isEmpty()) {
                return;
            }
            hand.add(drawPile.pop());
        }
    }

    private void reshuffle() {
        Collections.shuffle(discardPile);
        drawPile.addAll(discardPile);
        discardPile.clear();
    }

    public Card playCard(int handIndex) {
        Card card = hand.remove(handIndex);
        discardPile.add(card);
        return card;
    }

    public void discardHand() {
        discardPile.addAll(hand);
        hand.clear();
    }

    /** Read only, so other classes cannot change the hand directly. */
    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    public int getDrawPileSize() {
        return drawPile.size();
    }

    public int getDiscardPileSize() {
        return discardPile.size();
    }
}
