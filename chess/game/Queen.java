package chess.game;
public class Queen extends Piece{
    public static int[][] moves = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
    public Queen(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves; 
    }
}

