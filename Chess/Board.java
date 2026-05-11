package Chess;

import Chess.pieces.*;

import javax.swing.JPanel;
import java.awt.*;

public class Board extends JPanel {
    private Tile[][] tiles = Tile.buildTiles();
    private String turn = "white";

    Board() {
        setPreferredSize(new Dimension(400, 400));
        setBackground(Color.WHITE);
        setLayout(new GridLayout(8, 8));
        setOpaque(true);

        for (Tile[] row : tiles) {
            for (Tile tile : row) {
                add(tile);
            }
        }
        enableTurn();
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public String getTurn() {
        return turn;
    }
    
    public void nextTurn() {
        if (turn.equals("white")) turn = "black";
        else turn = "white";
    }

    public void enableTurn() {
        for (Tile[] row : tiles) {
            for (Tile t : row) {
                Component[] comps = t.getComponents();
                for (Component c : comps) {
                    if (!((Piece) c).getColor().equals(turn)) c.setEnabled(false);
                    else c.setEnabled(true);
                }
            }
        }
    }
}