package valcatraz.oggetti;

import valcatraz.terreno.ElementoNaturale;

public class Ascia extends Attrezzo {

    private static final String NOME = "Ascia";
    private static final String DESCRIZIONE = "attrezzo che si usa per spaccare blocchi tendenzialmente di legno!";
    private static final int NUM_UTILIZZI_MAX = 7;
    private static final int DANNO = 4;

    public Ascia() {
        super(NOME, DESCRIZIONE, NUM_UTILIZZI_MAX, DANNO);
        
    }

    @Override
    public void usaAttrezzo(ElementoNaturale elem) {
        if(this.isRotto() == false){
        this.subisciUsuraDaUtilizzo(1);
        elem.subisciDanno(DANNO);
        }
    }

}
