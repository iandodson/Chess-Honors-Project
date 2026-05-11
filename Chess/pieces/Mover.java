package Chess.pieces;

import Chess.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Mover extends Piece {
    private Piece piece;
    public Mover(Piece p) {
        super("gray", "mover");
        piece = p;
    }

    public void actionPerformed(ActionEvent e) {
        clear();

        if (piece.getName().equals("castle")) {
            Piece rook;
            Piece king;
            if (piece.getColor().equals("sWhite")){
                king = (Piece) tiles[7][4].getComponent(0);
                rook = (Piece) tiles[7][7].getComponent(0);
                tiles[7][6].add(king);
                tiles[7][5].add(rook);
            }
            if (piece.getColor().equals("lWhite")){
                king = (Piece) tiles[7][4].getComponent(0);
                rook = (Piece) tiles[7][0].getComponent(0);
                tiles[7][2].add(king);
                tiles[7][3].add(rook);
            }
            if (piece.getColor().equals("sBlack")){
                king = (Piece) tiles[0][4].getComponent(0);
                rook = (Piece) tiles[0][7].getComponent(0);
                tiles[0][6].add(king);
                tiles[0][5].add(rook);
            }
            if (piece.getColor().equals("lBlack")){
                king = (Piece) tiles[0][4].getComponent(0);
                rook = (Piece) tiles[0][0].getComponent(0);
                tiles[0][2].add(king);
                tiles[0][3].add(rook);
            }
        }
        else {
            Component[] comps = tiles[x][y].getComponents();
            if (comps.length != 0) tiles[x][y].remove(comps[0]);
            if (piece instanceof Pawn && (x == 0 || x == 7)) {
                if (piece.getColor().equals("white")) tiles[x][y].add(new Queen("white"));
                else tiles[x][y].add(new Queen("black"));
                piece.getParent().remove(piece.getParent().getComponent(0));
            }
            else tiles[x][y].add(piece);
        }

        piece.moved();
        b.nextTurn();
        b.enableTurn();
        frame.revalidate();
        frame.repaint();

        if (end()) {
            if (piece.getColor().equals("white")) JOptionPane.showMessageDialog(null, "White Wins!");
            else JOptionPane.showMessageDialog(null, "Black Wins!");
                    for (Tile[] row : tiles) {
            for (Tile tile : row) {
                Component[] comps = tile.getComponents();
                for (Component c : comps) {
                    c.setEnabled(false);
                }
            }
        }
        }
    }

    public boolean end() {
        int count = 0;
        for (Tile[] row : tiles) {
            for (Tile tile : row) {
                Component[] comps = tile.getComponents();
                for (Component c : comps) {
                    if (c instanceof King) {
                        count++;
                    }
                }
            }
        }
        return count != 2;
    }
}