public class Insegnante extends Persona{

    private Materia materie;

    public Insegnante(String nome, String cognome, String dataDiNascita, Materia materie){

        super(nome, cognome, dataDiNascita);
        this.materie = materie;
    }

    // Metodi getter
    public Materia getMaterie() {
        return materie;
    }
    @Override
    public String getNome() {
        return super.getNome();
    }
    @Override
    public String getCognome() {
        return super.getCognome();
    }
    @Override
    public String getDataDiNascita() {
        return super.getDataDiNascita();
    }

    // Metodi setter
    public void setMaterie(Materia materie) {
        this.materie = materie;
    }
    @Override
    public void setNome(String nome) {
        super.setNome(nome);
    }
    @Override
    public void setCognome(String cognome) {
        super.setCognome(cognome);
    }
    @Override
    public void setDataDiNascita(String dataDiNascita) {
        super.setDataDiNascita(dataDiNascita);
    }
    
}
