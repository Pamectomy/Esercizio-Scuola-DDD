public class Persona {
    private String nome;
    private String cognome;
    private String dataDiNascita;

    public Persona(String nome, String cognome, String dataDiNascita){

        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
    }

    // Metodi getter
    public String getNome() {
        return nome;
    }
    public String getCognome() {
        return cognome;
    }
    public String getDataDiNascita() {
        return dataDiNascita;
    }

    // Metodi setter
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public void setDataDiNascita(String dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }
}
