package valcatraz.oggetti;

import valcatraz.terreno.ElementoNaturale;

public abstract class Attrezzo extends Oggetto {

    private int danno;

    public Attrezzo(String nome, String descrizione, int numeroUtilizzi,int danno) {
        super(nome, descrizione, numeroUtilizzi);
        this.danno = danno;
    }

    
    public void usaAttrezzo(ElementoNaturale elem){
        if(this.isRotto() == false){
        this.subisciUsuraDaUtilizzo(1);
        elem.subisciDanno(this.danno);
        }
    }

    public int getDanno() {
        return danno;
    }

    public void setDanno(int danno) {
        this.danno = danno;
    }
   
    

}
