package valcatraz.posizioni;

import java.util.Objects;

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

    @Override
    public int hashCode() {
        return Objects.hash(this.dx,this.dy);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;
        Posizione other = (Posizione) obj;
        return this.dx == other.getDx() && this.dy == other.getDy();
    }

    @Override
    public String toString() {
        return "Posizione [dx=" + dx + ", dy=" + dy + "]";
    }
    
    
    
    

}
