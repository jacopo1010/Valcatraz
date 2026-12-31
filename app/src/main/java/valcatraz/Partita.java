package valcatraz;

import java.time.LocalDateTime;

import valcatraz.costruzioni.Catalogo;
import valcatraz.personaggi.Giocatore;
import valcatraz.terreno.Mondo;

public class Partita {

       
    private boolean isFinished;
    private LocalDateTime time;
    private Catalogo catalogo;
    private Mondo mondo;
    

    public Partita(){
        this.isFinished = false;
        this.time = LocalDateTime.now();
        this.mondo = new Mondo();
        this.catalogo = new Catalogo();
    }


    public boolean giocatoreIsVivo() {
        Giocatore player = this.mondo.getPlayer();
        if(player == null){
            throw new NullPointerException();
        }
        return player.getVita() != 0;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean isFinished) {
        this.isFinished = isFinished;
    }


    public LocalDateTime getTime() {
        return time;
    }


    public void setTime(LocalDateTime time) {
        this.time = time;
    }


    public Mondo getMondo() {
        return mondo;
    }


    public void setMondo(Mondo mondo) {
        this.mondo = mondo;
    }


    public Catalogo getCatalogo() {
        return catalogo;
    }


    public void setCatalogo(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    
    


   
    
    


}
