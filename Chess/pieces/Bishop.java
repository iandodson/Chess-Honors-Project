package Chess.pieces;

import Chess.*;

import java.awt.event.*;

public class Bishop extends Piece{
    public Bishop(String c) {
        super(c, "bishop");
    }

    public void actionPerformed(ActionEvent e) {
        clear();

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x+i, y+i, this)) break;
            tiles[x+i][y+i].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x+i, y-i, this)) break;
            tiles[x+i][y-i].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x-i, y+i, this)) break;
            tiles[x-i][y+i].add(new Mover(this));
        }

        for (int i = 1; i <= 7; i++){
            if (!tileCheck(x-i, y-i, this)) break;
            tiles[x-i][y-i].add(new Mover(this));
        }

        frame.revalidate();
        frame.repaint();
    }
}