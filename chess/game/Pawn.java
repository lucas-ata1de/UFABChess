package chess.game;
import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece{
    public static ArrayList<int[]> moves = new ArrayList<>(List.of(new int[]{-1,0}));
    public Pawn(int[] pos,int color){
        super(pos,color);
        this.possibleMovement=moves.toArray(new int[0][]); 
    }
}

