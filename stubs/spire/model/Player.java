package spire.model;

// TEMPORARY stub so the cards compile. Delete when Member 1 delivers Player.
public class Player {
    private int strength;

    public int calculateDamage(int base, Enemy target) {
        return base + strength;
    }

    public void addBlock(int amount) {
    }

    public void addStatus(StatusType type, int stacks) {
        if (type == StatusType.STRENGTH) {
            strength += stacks;
        }
    }

    public int getStatus(StatusType type) {
        return type == StatusType.STRENGTH ? strength : 0;
    }
}
