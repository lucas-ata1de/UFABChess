package chess.game;

public class Piece{
    protected int[] position;
    protected int color;
    protected int[][] possibleMovement;
    public Piece(int[] pos,int color){
        this.position = pos;
        this.color = color;
    }
    public int[] getPosition(){
        return this.position;
    }
    public int getColor(){
        return this.color;
    }
    public int[][] getMovement(){
        return this.possibleMovement;
    }
    public boolean move(int[] to){
        if(!moveable()) return false;
        this.position = to;
        return true;
    }
    public boolean moveable(){
        return true;
    }
}
