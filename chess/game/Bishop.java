package chess.game;
public class Bishop extends Piece{
    public static int[][] moves = {{-1,1},{1,1},{1,-1},{-1,-1}};
    public Bishop(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves; 
    }
}

