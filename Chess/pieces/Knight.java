package Chess.pieces;

import Chess.*;

import java.awt.event.*;
import java.io.*;

public class Knight extends Piece{
    public Knight(String c) {
        super(c, "knight");
    }

    public void actionPerformed(ActionEvent e) {
        clear();

        if (tileCheck(x-2, y-1, this)) tiles[x-2][y-1].add(new Mover(this));
        if (tileCheck(x-2, y+1, this)) tiles[x-2][y+1].add(new Mover(this));

        if (tileCheck(x-1, y-2, this)) tiles[x-1][y-2].add(new Mover(this));
        if (tileCheck(x-1, y+2, this)) tiles[x-1][y+2].add(new Mover(this));

        if (tileCheck(x+1, y-2, this)) tiles[x+1][y-2].add(new Mover(this));
        if (tileCheck(x+1, y+2, this)) tiles[x+1][y+2].add(new Mover(this));

        if (tileCheck(x+2, y-1, this)) tiles[x+2][y-1].add(new Mover(this));
        if (tileCheck(x+2, y+1, this)) tiles[x+2][y+1].add(new Mover(this));

        frame.revalidate();
        frame.repaint();
    }
    
}