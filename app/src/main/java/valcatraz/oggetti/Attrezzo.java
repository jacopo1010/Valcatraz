package valcatraz.oggetti;

import valcatraz.terreno.ElementoNaturale;

public abstract class Attrezzo extends Oggetto {

    private int danno;
    private int numeroUtilizziRimasti;

    public Attrezzo(String nome, String descrizione, int numeroUtilizzi,int danno) {
        super(nome, descrizione);
        this.numeroUtilizziRimasti = numeroUtilizzi;
        this.danno = danno;
    }
    
     public int getNumeroUtilizzi() {
        return numeroUtilizziRimasti;
    }


    public void subisciUsuraDaUtilizzo(int numeroUtilizzi) {
        this.numeroUtilizziRimasti -= numeroUtilizzi;
        if(this.numeroUtilizziRimasti < 0)
            this.numeroUtilizziRimasti = 0;
    }


    public boolean isRotto(){
        return this.numeroUtilizziRimasti == 0;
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
