public class Voto {

    private String data;
    private int valore;
    private Materia materia;

    public Voto(String data, int valore, Materia materia){

        this.data = data;
        this.valore = valore;
        this.materia = materia;
    }

    // Metodi getter
    public String getData() {
        return data;
    }
    public int getValore() {
        return valore;
    }
    public Materia getMateria() {
        return materia;
    }

    // Metodi setter
    public void setData(String data) {
        this.data = data;
    }
    public void setValore(int valore) {
        this.valore = valore;
    }
    public void setMateria(Materia materia) {
        this.materia = materia;
    }
}
