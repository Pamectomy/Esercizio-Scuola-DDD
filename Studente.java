public class Studente extends Persona{

    private Voto voti;

    public Studente(String nome, String cognome, String dataDiNascita, Voto voti){

        super(nome, cognome, dataDiNascita);
        this.voti = voti;
    }

    // Metodi getter
    public Voto getVoti() {
        return voti;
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
    public void setVoti(Voto voti) {
        this.voti = voti;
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
