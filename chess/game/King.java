package chess.game;
public class King extends Piece{
    public static int[][] moves = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
    public King(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves; 
    }
}

