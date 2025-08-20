import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

class Card {
    private int x, y;
    private boolean faceUp;
    private Image front, back;
    private static Color background = Color.WHITE;

    public static final int CLUBS = 0;
    public static final int DIAMONDS = 1;
    public static final int HEARTS = 2;
    public static final int SPADES = 3;

    private int rank; // Ace=1, 2=2, ..., King=13
    private int suit;

    public static int width = 71;
    public static int height = 96;

    private static String[] rankName = {
            "", "A", "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "J", "Q", "K"
    };

    private static String[] suitName = {"c", "d", "h", "s"};

    public Card(int s, int r, String frontFile, String backFile) {
        suit = s;
        rank = r;

        try {
            back = ImageIO.read(new File(backFile));
            front = ImageIO.read(new File(frontFile));
        } catch (IOException e) {
            System.out.println("Could not load image file");
            System.out.println("front=" + frontFile);
            System.out.println("back=" + backFile);
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public int getRank() { return rank; }
    public int getSuit() { return suit; }

    public boolean isAce() {
        return rank == 1;
    }

    public boolean isSix() {
        return rank == 6;
    }

    public boolean isSeven() {
        return rank == 7;
    }

    public boolean isKing() {
        return rank == 13;
    }

    public boolean isBlack() {
        return suit == CLUBS || suit == SPADES;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public boolean contains(int x1, int y1) {
        return x <= x1 && x1 <= x + width && y <= y1 && y1 <= y + height;
    }

    public void draw(Graphics g) {
        g.setColor(background);
        g.fillRect(x, y, width, height);

        Image image = faceUp ? front : back;

        if (image == null) {
            if (faceUp) {
                g.setColor(isBlack() ? Color.BLACK : Color.RED);
                String name = name();
                g.setFont(new Font("Sans Serif", Font.BOLD, 12));
                g.drawString(name, x, y + 10);
                g.drawString(name, x + width - 15, y + height - 10);
                g.setFont(new Font("Sans Serif", Font.BOLD, 32));
                g.drawString(name, x + width / 2 - 20, y + height / 2 + 15);
            } else {
                g.setColor(Color.LIGHT_GRAY);
                g.fillRect(x, y, width, height);
            }
        } else {
            g.drawImage(image, x, y, null);
        }
    }

    public void move(int x1, int y1) {
        this.x = x1;
        this.y = y1;
    }

    public void flip() {
        faceUp = !faceUp;
    }

    public void turnUp() {
        if (!faceUp) flip();
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    public String name() {
        if (rank < 1 || rank > 13) return "??";
        return suitName[suit] + rankName[rank];
    }

    public static String name(int suit, int rank) {
        if (rank < 1 || rank > 13) return "??";
        return suitName[suit] + rankName[rank];
    }

    public String toString() {
        return "Card[" + suit + " " + rank + " faceUp=" + faceUp + "]";
    }
}
