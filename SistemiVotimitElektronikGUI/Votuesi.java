package SistemiVotimitElektronikGUI;

import java.io.Serializable;
//import java.util.concurrent.BlockingQueue;
//import java.util.concurrent.ConcurrentHashMap;

public class Votuesi implements Serializable {
    private static final long serialVersionUID = 1L;

    private String emri;
    private String mbiemri;
    private String numriPersonal;
    private String qyteti;
    private String partia;

    public Votuesi(String emri, String mbiemri, String numriPersonal, String qyteti, String partia) {
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.numriPersonal = numriPersonal;
        this.qyteti = qyteti;
        this.partia = partia;
    }

    public String getEmri() { 
    	return emri;
    	}
    
    public String getMbiemri() {
    	return mbiemri;
    	}
    
    public String getNumriPersonal() { 
    	return numriPersonal;
    	}
    
    public String getQyteti() {
    	return qyteti;
    	}
    
    public String getPartia() {
    	return partia;
    	}
}