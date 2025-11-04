public class Board {
    private TileButton[][] tiles;
    public Board() {
        tiles = new TileButton[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                tiles[row][col] = new TileButton(row, col);
            }
        }
    }
    public TileButton getTile(int row, int col) {
        return tiles[row][col];
    }
    public boolean setTile(int row, int col, char tileChar) {
        TileButton tile = tiles[row][col];
        if(tile.isEmpty()){
            tile.setTile(tileChar);
            return true;
        }
        return false;
    }
    public boolean checkWin(char tileChar) {
        for (int i = 0; i < 3; i++) {
            if ((tiles[i][0].getTile() == tileChar && tiles[i][1].getTile() == tileChar && tiles[i][2].getTile() == tileChar) || (tiles[0][i].getTile() == tileChar && tiles[1][i].getTile() == tileChar && tiles[2][i].getTile() == tileChar)) {
                return true;
            }
        }
        if ((tiles[0][0].getTile() == tileChar && tiles[1][1].getTile() == tileChar && tiles[2][2].getTile() == tileChar) || (tiles[0][2].getTile() == tileChar && tiles[1][1].getTile() == tileChar && tiles[2][0].getTile() == tileChar)) {
            return true;
        }
        return false;
    }
    public boolean isFull(){
        for(int row = 0; row < 3; row++){
            for(int col = 0; col < 3; col++){
                if(tiles[row][col].isEmpty()){
                    return false;
                }
            }

        }
        return true;
    }
}
