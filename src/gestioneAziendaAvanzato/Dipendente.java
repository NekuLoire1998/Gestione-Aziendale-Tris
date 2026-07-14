package gestioneAziendaAvanzato;

public class Dipendente {
	private int id;
	private String nome;
	private String cognome;
	private String luogo;
	private String data;
	private String sesso;
	private String ruolo;
	private String titolo;
	private double stipendio;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public String getLuogo() {
		return luogo;
	}
	public void setLuogo(String luogo) {
		this.luogo = luogo;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getSesso() {
		return sesso;
	}
	public void setSesso(String sesso) {
		this.sesso = sesso;
	}
	public String getRuolo() {
		return ruolo;
	}
	public void setRuolo(String ruolo) {
		this.ruolo = ruolo;
	}
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public double getStipendio() {
		return stipendio;
	}
	public void setStipendio(double stipendio) {
		this.stipendio = stipendio;
	}
	public Dipendente(int id, String nome, String cognome, String luogo, String data, String sesso, String ruolo,
			String titolo, double stipendio) {
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
		this.luogo = luogo;
		this.data = data;
		this.sesso = sesso;
		this.ruolo = ruolo;
		this.titolo = titolo;
		this.stipendio = stipendio;
	}
	public Dipendente() {

	}
	@Override
	public String toString() {
		return "Dipendente [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", luogo=" + luogo + ", data=" + data
				+ ", sesso=" + sesso + ", ruolo=" + ruolo + ", titolo=" + titolo + ", stipendio=" + stipendio + "]";
	}

}

