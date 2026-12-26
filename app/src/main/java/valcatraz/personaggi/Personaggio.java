package valcatraz.personaggi;

import java.util.UUID;

import valcatraz.posizioni.Direzione;
import valcatraz.posizioni.Posizione;

public abstract class Personaggio {

    private final UUID id;
    private String name;
    private int vita;
    private Posizione posizione;

    public Personaggio(String name, int vita, Posizione posizione) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.vita = vita;
        this.posizione = posizione;
    }

    protected abstract void mena();

    public void sposta(Direzione direzione) {
        if (direzione != null) {
            Posizione nuova = this.getPosizione().creaNuovaPosizioneSpostata(direzione);
            this.setPosizione(nuova);
        }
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

}
