import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

class SimpleGame extends JPanel implements MouseListener,Game {

    private final ArrayList<Pile> piles = new ArrayList<>();
    private final ArrayList<Pile> otherPiles = new ArrayList<>();
    private final ArrayList<Pile> acePiles = new ArrayList<>();

    private Pile stockPile;
    private ThrowPile throwPile;

    static final int cardWidth = Card.width;
    static final int cardHeight = Card.height;

    static final int xSpace = cardWidth + 10;
    static final int ySpace = cardHeight + 10;
    static final int tab = 10;

    private Pile selected;

    public SimpleGame () {

        initPiles();
        initDeckAndDeal();
    }

    //Initiera alla piles med både ess och spelplan
    private void initPiles() {
        throwPile = new ThrowPile(xSpace*2, ySpace);
        stockPile = new StockPile(xSpace*1, ySpace, throwPile);

        piles.add(stockPile);
        piles.add(throwPile);

        //8 ace piles (målhögar)
        for(int i = 0; i < 8; i++)
        {
            Pile ace = new PileOfAce(xSpace * (3 + i), ySpace);
            acePiles.add(ace);
            piles.add(ace);
        }
        //10 andra piles (spelplan)
        for(int i = 0; i < 10; i++)
        {
            Pile pile = new OtherPile(xSpace * (1 + i), ySpace * 2);
            otherPiles.add(pile);
            piles.add(pile);
        }
    }
    // Initierar två kortlekar, blandar dem och delar ut kort till spelhögarna och draghögen.
    private void initDeckAndDeal()
    {
        Deck firstDeck = new Deck(false);
        Deck secondDeck = new Deck(false);

        ArrayList<Card> allCards = new ArrayList<>(firstDeck.getCards());
        allCards.addAll(secondDeck.getCards());
        Collections.shuffle(allCards);

        // Lägg ut 4 kort i varje spelhög
        for (Pile pile : otherPiles) {
            for (int i = 0; i < 4; i++) {
                Card c = allCards.remove(0);
                c.flip();  // Alla kort ska visas uppåt
                pile.add(c);
            }
        }

        //Resterna kort
        for(Card c : allCards)
        {
            stockPile.add(c);
        }
    }

    public void paintComponent (Graphics g) {
        super.paintComponent(g);

        g.setColor( Color.GREEN );

        g.fillRect( 0, 0, getWidth(), getHeight() );

        for (Pile p : piles) {
            p.draw(g, selected);
        }
    }

    public void mouseClicked (MouseEvent e) {

        int x = e.getX();
        int y = e.getY();

        for (Pile p : piles) {
            if (p.contains(x,y)) {
                p.click(this);
                repaint();
                return; // only click on one pile
            }
        }
        // Allow the user to unselect by clicking on the board
        setSelected(null);
        repaint();
    }


    public void mouseEntered(MouseEvent e){}
    public void mouseExited(MouseEvent e){}
    public void mousePressed(MouseEvent e){}
    public void mouseReleased(MouseEvent e){}

    public void setSelected(Pile p) {
        selected = p;
    }

    public Pile getSelected() {
        return selected;
    }


    static public void main(String[] args) {
        SimpleGame p = new SimpleGame();
        JFrame f = new JFrame();

        f.getContentPane().setLayout(new BorderLayout());
        f.getContentPane().add(new Control(), BorderLayout.NORTH);
        f.getContentPane().add(p, BorderLayout.CENTER);

        p.addMouseListener(p);

	f.setBounds(100, 100, 800, 500);

        f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
        f.setVisible(true);

    }
}
