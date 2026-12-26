package valcatraz.oggetti;

import valcatraz.terreno.ElementoNaturale;

public class Piccone extends Attrezzo{

    private static final String NOME = "Piccone";
    private static final String DESCRIZIONE = "attrezzo che si usa per spaccare blocchi tendenzialmente di pietra!";
    private static final int NUM_UTILIZZI_MAX = 10;
    private static final int DANNO = 3;
    private int numVolteUsato;

    public Piccone(String nome, String descrizione, int numeroUtilizzi, int danno) {
        super(NOME, DESCRIZIONE, NUM_UTILIZZI_MAX, DANNO);
        this.numVolteUsato = 0;
    }

    @Override
    public void usaAttrezzo(ElementoNaturale elem) {
        this.numVolteUsato++;
        elem.subisciDanno(DANNO);
    }


    

}
