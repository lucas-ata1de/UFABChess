package chess.game;
public class Square{
    private int[] coordenate;
    private Piece P;
    protected boolean threatened=0;
    public Square(int[] coordenate,Piece P){
        this.coordenate = coordenate;
        setPiece(P);
    }
    public void setPiece(Piece P){
        this.P=P;
    }
    public Piece unsetPiece(){
        Piece newP = this.P;
        this.P=null;
        return newP;
    }
    public Piece getPiece(){
        return this.P;
    }
    

}

