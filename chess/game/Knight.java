package chess.game;
public class Knight extends Piece{
    public static int[][] moves = {{-2,1},{-1,2},{1,2},{2,1},{2,-1},{1,-2},{-1,-2},{-2,-1}};
    public Knight(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves; 
    }
}

