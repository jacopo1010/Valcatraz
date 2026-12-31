package valcatraz.costruzioni;

import java.util.Objects;
import java.util.UUID;

public class ParteDelProgetto {

    private final UUID id;
    private final String nome;
    private final String descrizione;
   
    public ParteDelProgetto(String nome, String descrizione) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.descrizione = descrizione;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public UUID getId() {
        return id;
    }

    @Override
    public int hashCode() {
       return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        ParteDelProgetto other = (ParteDelProgetto) obj;
        return this.id.equals(other.getId());
    }
    
    
    
    
}
