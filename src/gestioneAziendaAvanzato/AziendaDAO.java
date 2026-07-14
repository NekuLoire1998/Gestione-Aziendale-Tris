package gestioneAziendaAvanzato;

import java.util.ArrayList;

public class AziendaDAO {
	ArrayList<Dipendente> dipendenti=new ArrayList<>();
	public boolean inserisci(Dipendente d) {
		return dipendenti.add(d);
	}
	public ArrayList<Dipendente> leggi(){
		return dipendenti;
	}
}
