package spire.model;

// TEMPORARY stub. getDamageTaken() is only used by DeckTest.
public class Enemy {
    private int damageTaken;

    public void takeDamage(int amount) {
        damageTaken += amount;
    }

    public int getDamageTaken() {
        return damageTaken;
    }
}
