package chess.game;
public class Rook extends Piece{
    public static int[][] moves = {{-1,0},{0,1},{1,0},{0,-1}};
    public Rook(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves; 
    }
}

