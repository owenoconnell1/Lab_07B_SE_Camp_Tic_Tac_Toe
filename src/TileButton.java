import javax.swing.*;

public class TileButton extends JButton {
    private int row;
    private int col;
    private char tile;
    public TileButton(int row, int col) {
        this.row = row;
        this.col = col;
    }
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public char getTile() {
        return tile;
    }
    public void setTile(char tile) {
        this.tile = tile;
        setText(String.valueOf(tile));
    }
    public boolean isEmpty() {
        return tile == '\0';
    }
}
