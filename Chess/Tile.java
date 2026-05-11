package Chess;

import Chess.pieces.*;

import javax.swing.*;
import java.awt.*;

public class Tile extends JLayeredPane {
    Tile() {
        setLayout(new BorderLayout());
        setOpaque(true);
    }

    public void setColor(Color c) {
        setBackground(c);
    }

    public static Piece[][] pieceSet() {
        Piece[][] set = new Piece[4][8];
        set[0][0] = new Rook("black");
        set[0][1] = new Knight("black");
        set[0][2] = new Bishop("black");
        set[0][3] = new Queen("black");
        set[0][4] = new King("black");
        set[0][5] = new Bishop("black");
        set[0][6] = new Knight("black");
        set[0][7] = new Rook("black");

        for (int i = 0; i < 8; i ++) {
            set[1][i] = new Pawn("black");
            set[2][i] = new Pawn("white");
        }

        set[3][0] = new Rook("white");
        set[3][1] = new Knight("white");
        set[3][2] = new Bishop("white");
        set[3][3] = new Queen("white");
        set[3][4] = new King("white");
        set[3][5] = new Bishop("white");
        set[3][6] = new Knight("white");
        set[3][7] = new Rook("white");
        return set;
    }

    public static Tile[][] buildTiles(){
        Piece[][] set = pieceSet();
        Tile[][] tiles = new Tile[8][8];
        Color cream = Color.decode("#F8F3EA");
        Color blue = Color.decode("#4B0082");
        Color c = cream;
        int count = 0;
        for (int i = 0; i < tiles.length; i++){
            for (int j = 0; j < tiles[i].length; j++){
                tiles[i][j] = new Tile();
                tiles[i][j].setColor(c);

                if (i == 0 || i == 1 || i == 6 || i == 7) tiles[i][j].add(set[count][j]);

                if (c == cream) c = blue;
                else c = cream;
            }
            if (i == 0 || i == 1 || i == 6 || i == 7) count++;

            if (c == cream) c = blue;
            else c = cream;
        }
        return tiles;
    }
}
