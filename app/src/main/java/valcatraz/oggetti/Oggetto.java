package valcatraz.oggetti;

import java.util.Objects;
import java.util.UUID;

public abstract class Oggetto {

    private final UUID id;
    private String nome;
    private String descrizione;
    private int numeroUtilizziMax;
    
    
    public Oggetto(String nome, String descrizione, int numeroUtilizzi) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.descrizione = descrizione;
        this.numeroUtilizziMax = numeroUtilizzi;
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


    public int getNumeroUtilizzi() {
        return numeroUtilizziMax;
    }


    public void subisciUsuraDaUtilizzo(int numeroUtilizzi) {
        this.numeroUtilizziMax -= numeroUtilizzi;
        if(this.numeroUtilizziMax < 0)
            this.numeroUtilizziMax = 0;
    }


    public boolean isRotto(){
        return this.numeroUtilizziMax == 0;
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

    

}
