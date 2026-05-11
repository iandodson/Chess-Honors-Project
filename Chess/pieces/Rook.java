package Chess.pieces;

import Chess.*;

import java.awt.event.*;

public class Rook extends Piece{
    public Rook(String c) {
        super(c, "rook");
    }

    public void actionPerformed(ActionEvent e) {
        clear();

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x+i, y, this)) break;
            tiles[x+i][y].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x-i, y, this)) break;
            tiles[x-i][y].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x, y+i, this)) break;
            tiles[x][y+i].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x, y-i, this)) break;
            tiles[x][y-i].add(new Mover(this));
        }

        frame.revalidate();
        frame.repaint();
    }
}