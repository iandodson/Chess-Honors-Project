package Chess;

import Chess.pieces.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.util.*;

public class Piece extends JButton implements MouseListener, ActionListener {
    protected String color;
    protected String name;
    protected int scale = 40;

    protected Tile t;
    protected Tile[][] tiles;
    protected int x;
    protected int y;
    protected Board b;
    protected JFrame frame;

    protected boolean moved = false;

    public Piece(String c, String n) {
        color = c;
        name = n;
        if (name.equals("mover")) {
            scale = 20;
        }

        ImageIcon icon = new ImageIcon("img/" + color + "-" + name + ".png");
        Image image = icon.getImage();
        Image scaledImage = image.getScaledInstance(scale, scale, Image.SCALE_SMOOTH);

        setIcon(new ImageIcon(scaledImage));

        addMouseListener(this);
        addActionListener(this);

        setBorderPainted(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
    }

    public void actionPerformed(ActionEvent e) {}

    public void mouseClicked(MouseEvent e) {}
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        t = (Tile)this.getParent();
        b = (Board)t.getParent();
        tiles = b.getTiles();
        int[] index = indexTile(t, tiles);
        x = index[0];
        y = index[1];
        frame = (JFrame)t.getParent().getParent().getParent().getParent().getParent();
    }
    public void mouseExited(MouseEvent e) {
        setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
    }

    public static int[] indexTile(Tile t, Tile[][] tiles) {
        int[] index = new int[2];
        boolean flag = false;
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                if (tiles[i][j] == t) {
                    index[0] = i;
                    index[1] = j;
                    flag = true;
                    break;
                }
            }
            if (flag) break;
        }
        return index;
    }

    public void clear() {
        for (Tile[] row : tiles) {
            for (Tile tile : row) {
                Component[] comps = tile.getComponents();
                for (Component c : comps) {
                    if (c instanceof Mover) {
                        tile.remove(c);
                    }
                }
            }
        }
    }

    public void moved() {
        moved = true;
    }

    public boolean getMoved() {
        return moved;
    }

    public String getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public boolean tileCheck(int x, int y, Piece p) {
        if (x >= 0 && x <= 7 && y >= 0 && y <= 7) {
            Component[] comps = tiles[x][y].getComponents();
            if (comps.length != 0) {
                if (((Piece)comps[0]).getColor() != p.getColor()) {
                    Mover m = new Mover(p);
                    tiles[x][y].setLayer(m, 2);
                    tiles[x][y].add(m);
                }
                return false;
            }
            return true;
        }
        return false;
    }
}

