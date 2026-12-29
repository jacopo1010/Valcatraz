package valcatraz.utils;

import valcatraz.posizioni.Direzione;

public class TraduttoreDiDirezioni {

    private TraduttoreDiDirezioni() {

    }

    public static Direzione traduciDirezione(String direzione) {
        for (Direzione d : Direzione.values()) {
            if (d.name().equalsIgnoreCase(direzione))
                return d;
        }
        return null;
    }

}
