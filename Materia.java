public class Materia {
    
    private String descrizione;
    private int ID;

    public Materia(String descrizione, int ID){
        
        this.descrizione = descrizione;
        this.ID = ID;
    }

    // Metodi getter
    public String getDescrizione() {
        return descrizione;
    }
    public int getID() {
        return ID;
    }

    // Metodi setter
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public void setID(int iD) {
        ID = iD;
    }
}
