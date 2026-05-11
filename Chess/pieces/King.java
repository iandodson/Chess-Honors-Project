package Chess.pieces;

import Chess.*;

import java.awt.event.*;

public class King extends Piece{
    public King(String c) {
        super(c, "king");
    }

    public void actionPerformed(ActionEvent e) {
        clear();
        castle();
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) j++;
                if (tileCheck(x+i, y+j, this)) tiles[x+i][y+j].add(new Mover(this));
            }
        }
        frame.revalidate();
        frame.repaint();
    }

    public void castle() {
        if (this.color == "white") {
            if (tiles[7][7].getComponents().length != 0) {
                if (!this.moved && !((Piece) tiles[7][7].getComponent(0)).getMoved()) {
                    if(tiles[7][6].getComponents().length == 0 && tiles[7][5].getComponents().length == 0) {
                        tiles[7][6].add(new Mover(new Piece("sWhite", "castle")));
                    }
                }
            }
            if (tiles[7][0].getComponents().length != 0) {
                if (!this.moved && !((Piece) tiles[7][0].getComponent(0)).getMoved()) {
                    if(tiles[7][1].getComponents().length == 0 && tiles[7][2].getComponents().length == 0 && tiles[7][3].getComponents().length == 0) {
                        tiles[7][2].add(new Mover(new Piece("lWhite", "castle")));
                    }
                }
            }
        }
        else {
            if (tiles[0][7].getComponents().length != 0) {
                if (!this.moved && !((Piece) tiles[0][7].getComponent(0)).getMoved()) {
                    if(tiles[0][6].getComponents().length == 0 && tiles[0][5].getComponents().length == 0) {
                        tiles[0][6].add(new Mover(new Piece("sBlack", "castle")));
                    }
                }
            }
            if (tiles[0][0].getComponents().length != 0) {
                if (!this.moved && !((Piece) tiles[0][0].getComponent(0)).getMoved()) {
                    if(tiles[0][1].getComponents().length == 0 && tiles[0][2].getComponents().length == 0 && tiles[0][3].getComponents().length == 0) {
                        tiles[0][2].add(new Mover(new Piece("lBlack", "castle")));
                    }
                }
            }
        }
    }
}