package Chess.pieces;

import Chess.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Pawn extends Piece {
    public Pawn(String c) {
        super(c, "pawn");
    }

    public void actionPerformed(ActionEvent e) {
        clear();
        if (color.equals("white")) {
            super.tileCheck(x-1, y+1, this);
            super.tileCheck(x-1, y-1, this);
            if (tileCheck(x-1, y, this)) {
                tiles[x-1][y].add(new Mover(this));
                if (!moved && tileCheck(x-2, y, this)) tiles[x-2][y].add(new Mover(this));
            }
        }
        else {
            super.tileCheck(x+1, y+1, this);
            super.tileCheck(x+1, y-1, this);
            if (tileCheck(x+1, y, this)) {
                tiles[x+1][y].add(new Mover(this));
                if (!moved && tileCheck(x+2, y, this)) tiles[x+2][y].add(new Mover(this));
            }
        }
        frame.revalidate();
        frame.repaint();
    }

    public boolean tileCheck(int x, int y, Piece p) {
        if (x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            Component[] comps = tiles[x][y].getComponents();
            return comps.length == 0;
        }
        return false;
    }

    public void promote(int mx, int my) {
        if (color == "white") {
            tiles[mx][my].remove(this);
            tiles[mx][my].add(new Queen("white"));
        }
        else {
            tiles[mx][my].remove(this);
            tiles[mx][my].add(new Queen("black"));
        }
    }
}