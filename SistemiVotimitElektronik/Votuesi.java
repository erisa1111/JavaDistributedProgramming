package SistemiVotimitElektronik;

import java.io.Serializable;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class Votuesi implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String partia;

    public Votuesi(String username, String partia) {
        this.username = username;
        this.partia = partia;
    }

    public String getUsername() {
        return username;
    }

    public String getPartia() {
        return partia;
    }
}