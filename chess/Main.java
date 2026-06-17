package chess;
import chess.game.*;
import java.util.Scanner;

public class Main{
    private boolean gameover=false;
    public static void main(String args[]){
        Board b = new Board();
        Scanner s = new Scanner(System.in);
        int x1=0,y1,x2,y2;
        while(x1!=-1){
            x1=s.nextInt(),y1=s.nextInt(),x2=s.nextInt(),y2=s.nextInt();
            b.movePiece(x1,y1,x2,y2);
            b.printBoard();
        }

    }
}
