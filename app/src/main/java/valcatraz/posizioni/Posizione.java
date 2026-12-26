package valcatraz.posizioni;

public class Posizione {

    public final int dx;
    public final int dy;


    public Posizione(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public Posizione creaNuovaPosizioneSpostata(Direzione direzione){
        return new Posizione(direzione.getX() + this.dx, direzione.getY()+this.dy);
    }


    

}
