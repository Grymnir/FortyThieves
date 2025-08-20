public class OtherPile extends Pile {

    static final int VERTICAL_OFFSET = 20;

    public OtherPile(int x, int y) {
        super(x, y);
    }

    // Bestämmer om ett kort får placeras: måste ha olika färg och lägre rank
    @Override
    public boolean canAccept(Card c) {
        if (isEmpty()) {
            return true;
        }

        Card topCard = top();

        // Acceptera bara kort med olika färg och ett rank-steg lägre
        return !isSameColor(topCard, c) && topCard.getRank() == c.getRank() + 1;
    }

    //Kontrollerar om två kort har samma färg. Röd eller svart.
    private boolean isSameColor(Card a, Card b) {
        return isRed(a) == isRed(b);
    }

    private boolean isRed(Card c) {
        return c.getSuit() == Card.HEARTS || c.getSuit() == Card.DIAMONDS;
    }

    @Override
    void add(Card c) {
        int depth = size();
        super.add(c);
        c.move(getX(), getY() + depth * VERTICAL_OFFSET);
    }

    @Override
    public boolean canRelease() {
        return true;
    }
}
