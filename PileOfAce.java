public class PileOfAce extends Pile {

    public PileOfAce(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean canAccept(Card c) {
        // Om högen är tom måste kortet vara ett ess
        if (isEmpty()) {
            return c.isAce();
        }

        // Om högen inte är tom, kontrollera att sviten är samma och att kortet är ett steg högre än det översta kortet i högen
        Card topCard = top();
        return topCard.getSuit() == c.getSuit() && topCard.getRank() + 1 == c.getRank();

    }

    @Override
    public void add(Card c) {
        super.add(c);
        c.move(getX(), getY());
    }

    @Override
    public boolean canRelease() {
        return true;
    }
}
