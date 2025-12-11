package h1;

public class Bruch {

    int zaehler;
    int nenner;

    public Bruch(int zaehler, int nenner) {
    	
        this.zaehler = zaehler;
        
        this.nenner = nenner;
        
    }

    private int ggT(int x, int y) {
    	
        while (y != 0) {
        	
            int rest = x % y;
            x = y;
            y = rest;
            
        }
        
        return x;
        
    }

    public void shorten() {
    	
        int g = ggT(zaehler, nenner);
        zaehler /= g;
        nenner /= g;
        
    }

    public boolean hasSameValueAs(Bruch b) {
    	
        this.shorten();
        b.shorten();
        return this.zaehler == b.zaehler && this.nenner == b.nenner;
        
    }
    
}

