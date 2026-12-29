package valcatraz.posizioni;

public enum Direzione {

    NORD(0,1),
    SUD(0,-1),
    EST(1,0),
    OVEST(-1,0);

    private final int x;
    private final int y;

    Direzione(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    
}
