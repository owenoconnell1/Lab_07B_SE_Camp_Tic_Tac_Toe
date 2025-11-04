import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Game extends JFrame {
    private char currentPlayer;
    private Board board;
    public Game(){
        currentPlayer = 'X';
        board = new Board();
        setTitle("TicTacToe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                TileButton tile = board.getTile(row, col);
                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        handleMove(tile);
                    }
                });
                add(tile);
            }
        }
        setVisible(true);
        setSize(800, 600);
    }
    public void handleMove(TileButton tile) {
        if(!tile.isEmpty()){
            return;
        }
        board.setTile(tile.getRow(), tile.getCol(), currentPlayer);
        if (board.checkWin(currentPlayer)) {
            int option = JOptionPane.showConfirmDialog(this, currentPlayer + " wins! Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if(option == JOptionPane.YES_OPTION){
                resetGame();
            } else {
                System.exit(0);
            }
            return;
        }
        if(board.isFull()){
            int option = JOptionPane.showConfirmDialog(this, "Tie! Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
            if(option == JOptionPane.YES_OPTION){
                resetGame();
            } else {
                System.exit(0);
            }
        }
        if(currentPlayer == 'X'){
            currentPlayer = 'O';
        }
        else{
            currentPlayer = 'X';
        }
    }
    public void resetGame(){
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board.getTile(row, col).setTile('\0'); // clear the tile
            }
        }
        currentPlayer = 'X';
    }
    public static void main(String[] args) {
        new Game();
    }
}
