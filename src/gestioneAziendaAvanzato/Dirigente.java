package gestioneAziendaAvanzato;

public class Dirigente extends Manager {
private String livello;

public String getLivello() {
	return livello;
}

public void setLivello(String livello) {
	this.livello = livello;
}

public Dirigente(int id, String nome, String cognome, String luogo, String data, String sesso, String ruolo,
		String titolo, double stipendio, String area, String livello) {
	super(id, nome, cognome, luogo, data, sesso, ruolo, titolo, stipendio, area);
	this.livello = livello;
}
public Dirigente() {
	
}

@Override
public String toString() {
	return "Dirigente [livello=" + livello + "]";
}
}
