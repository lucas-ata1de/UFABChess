package chess.game;

public class Board{
    private Square[][] b= new Square[8][8];
    public Board(){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                Piece p = null; 
                if(i==1 || i==6){ //casas de peao
                    p= new Pawn(new int[]{i,j},0);
                }else if(i==0 || i==7){ // casas onde nn tem peao e nn são vazias
                    if(j==0 || j==7){ // torre
                        p= new Rook(new int[]{i,j},i/4);
                    }else if(j==1 || j==6){ //cavalo
                        p= new Knight(new int[]{i,j},i/4);
                    }else if(j==2 || j==5){ //bispo
                        p= new Bishop(new int[]{i,j},i/4);
                    }else if(j==3){ // rainha
                        p= new Queen(new int[]{i,j},i/4);
                    }else{ //rei
                        p= new King(new int[]{i,j},i/4);
                    }
                }

                b[i][j] = new Square(new int[]{i,j},p);
            }
        }
    }
    public Square getSquare(int x,int y){
        return this.b[x][y];
    }
    public boolean movePiece(int x1,int y1,int x2,int y2){
        Square s1 = b[x1][y1];
        Square s2 = b[x2][y2];
        Piece p1 = s1.getPiece();
        Piece p2 = s2.getPiece();
        if(p1==null){
            System.out.println("Nao tem peça nessa casa!");
            return false;
        }
        if(p2!=null && p2.getColor()==p1.getColor()){
            System.out.println("Casa ocupada!");
            return false;
        }
        p1.move(new int[]{x2,y2});
        s2.setPiece(p1);
        s1.unsetPiece();
        calcThreats(p2);
        return true;
    }
    public void calcThreats(Piece p){
        int[][] moves;
        for(int[] move : moves){
            for(){

            }
        }
    }
    public void printBoard(){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                Piece P = b[i][j].getPiece();
                if(P==null) continue;
                if(P instanceof Pawn){
                    System.out.print("i");
                }else if(P instanceof Queen){
                    System.out.print("Q");
                }else if(P instanceof King){
                    System.out.print("K");
                }else if(P instanceof Knight){
                    System.out.print("C");
                }else if(P instanceof Bishop){
                    System.out.print("B");
                }else if(P instanceof Rook){
                    System.out.print("R");
                }else{
                    System.out.print("-");
                }
            }
            System.out.println("");
        }
    }
}
