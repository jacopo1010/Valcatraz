package valcatraz.oggetti;

import java.util.Objects;
import java.util.UUID;

public abstract class Oggetto {

    private final UUID id;
    private String nome;
    private String descrizione;
    
    
    
    public Oggetto(String nome, String descrizione) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.descrizione = descrizione;
    }


    public UUID getId() {
        return id;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getDescrizione() {
        return descrizione;
    }


    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.id);
    }

    @Override 
    public boolean equals(Object obj){
        if(obj == null || this.getClass() != obj.getClass())
            return false;
        Oggetto other = (Oggetto) obj;
        return this.id.equals(other.getId());
    }


    @Override
    public String toString() {
        return "Oggetto [id=" + id + ", nome=" + nome + ", descrizione=" + descrizione + "]";
    }

    

}
