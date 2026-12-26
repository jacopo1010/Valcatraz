package valcatraz.oggetti;

import valcatraz.terreno.ElementoNaturale;

public abstract class Attrezzo extends Oggetto {

    private int danno;

    public Attrezzo(String nome, String descrizione, int numeroUtilizzi,int danno) {
        super(nome, descrizione, numeroUtilizzi);
        this.danno = danno;
    }

    
    protected abstract void usaAttrezzo(ElementoNaturale elem);

    public int getDanno() {
        return danno;
    }

    public void setDanno(int danno) {
        this.danno = danno;
    }
   
    

}
