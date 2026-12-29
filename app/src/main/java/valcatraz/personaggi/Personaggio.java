package valcatraz.personaggi;

import java.util.UUID;

import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;
import valcatraz.terreno.ElementoNaturale;
import valcatraz.terreno.Mondo;

public abstract class Personaggio {

    private final UUID id;
    private String name;
    private int vita;
    private Posizione posizione;
    private Mondo mondo;

    public Personaggio(String name, int vita, Posizione posizione, Mondo mondo) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.vita = vita;
        this.posizione = posizione;
        this.mondo = mondo;
    }

    protected abstract ElementoNaturale mena(ElementoNaturale elem);

    protected abstract Personaggio mena(Personaggio personaggio);

    public boolean sposta(Direzione direzione) {
        if (direzione != null) {
            Posizione nuova = this.getPosizione().creaNuovaPosizioneSpostata(direzione);
            if (this.mondo.isPosizioneOccupata(nuova) == false){
                 /* prima lo elimino dalla map per aggiornare la map  */
                this.mondo.eliminaPersonaggio(this);
                this.setPosizione(nuova);
                this.mondo.aggiungiPersonaggio(this);
                return true;
            }else{
                return false;
            }
        }
        return false;
    }

    public void subisciDanno(int danno){
        this.vita -= danno;
        if(this.vita < 0)
            this.vita = 0;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVita() {
        return vita;
    }

    public void setVita(int vita) {
        this.vita = vita;
    }

    public Posizione getPosizione() {
        return posizione;
    }

    public void setPosizione(Posizione posizione) {
        this.posizione = posizione;
    }

    public Mondo getMondo() {
        return mondo;
    }

    public void setMondo(Mondo mondo) {
        this.mondo = mondo;
    }

   

}
