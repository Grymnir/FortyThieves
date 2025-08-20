import java.util.*;

public class Deck {

    // Bild för baksidan av kortet
    private static final String BACK_IMAGE = "img/b1fv.gif";

    // Kortfärger (svit): spader, hjärter, ruter, klöver
    private static final String[] SUITS = {"s", "h", "d", "c"};

    // Kortvalörer: 1 (ess), 2?10, knekt, dam, kung
    private static final String[] RANKS = {
            "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "j", "q", "k"
    };

    // Lista som innehåller alla kort i leken
    private final List<Card> cards = new ArrayList<>();

    // Slumpgenerator för att blanda leken
    private final Random random = new Random();

    /**
     * Skapar en ny enkel kortlek (52 kort).
     */
    public Deck() {
        this(false);
    }

    /**
     * Skapar en ny kortlek.
     * @param doubleDeck Om true skapas en dubbel kortlek (104 kort).
     */
    public Deck(boolean doubleDeck) {
        int copies = doubleDeck ? 2 : 1;

        for (int d = 0; d < copies; d++) {
            for (int s = 0; s < SUITS.length; s++) {
                for (int r = 0; r < RANKS.length; r++) {
                    String front = "img/" + SUITS[s] + RANKS[r] + ".gif";
                    // Skapar nytt kort. r+1 används om 1 = ess, 13 = kung.
                    cards.add(new Card(s, r + 1, front, BACK_IMAGE));
                }
            }
        }
    }

    /**
     * Blandar kortleken med hjälp av Collections.shuffle.
     */
    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    /**
     * Kollar om kortleken är tom.
     * @return true om inga kort finns kvar.
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Tar bort och returnerar det översta kortet i leken.
     * @return det översta kortet.
     */
    public Card draw() {
        return cards.remove(cards.size() - 1);
    }

    /**
     * Returnerar en kopia av kortlistan.
     * Skyddar den interna listan från att ändras utifrån.
     * @return en ny lista med korten i leken.
     */
    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }
}
