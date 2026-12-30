package valcatraz.costruzioni;

import java.util.Objects;
import java.util.UUID;

import valcatraz.posizioni.Posizione;

public class Edificio {

    private final UUID id;
    private final String nome;
    private final String descrizione;
    private int vita;
    private Posizione posizione;
    private Progetto progetto;

    public Edificio(String nome, String descrizione, int vita, Posizione posizione, Progetto progetto) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.descrizione = descrizione;
        this.vita = vita;
        this.posizione = posizione;
        this.progetto = progetto;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public Posizione getPosizione() {
        return posizione;
    }

    public void setPosizione(Posizione posizione) {
        this.posizione = posizione;
    }

    public int getVita() {
        return vita;
    }

    public void setVita(int vita) {
        this.vita = vita;
    }

    public Progetto getProgetto() {
        return progetto;
    }

    public void setProgetto(Progetto progetto) {
        this.progetto = progetto;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.posizione);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        Edificio other = (Edificio) obj;
        return this.id.equals(other.getId()) && this.posizione.equals(other.getPosizione());

    }

}
