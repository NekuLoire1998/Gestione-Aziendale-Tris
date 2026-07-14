package gestioneAziendaAvanzato;

import java.util.ArrayList;
import java.util.Scanner;

public class Avvio {

	public static void main(String[] args) {
		Vista v=new Vista();
		Dipendente d=null;
		AziendaDAO dao=new AziendaDAO();
		boolean risultatoOp=true;
		ArrayList<Dipendente> dipendenti=null; 
		int scelta=0;
		do {
			v.menu();
			scelta = v.leggiIntero("Scegli un opzione del menu");
			switch (scelta){
			case 1: 
				v.menuDipendenti();
				scelta= v.leggiIntero("Scegli il tipo di dipendente da inserire: ");

				switch(scelta) {
				case 1:
					//STEP 1: Creo un nuovo oggetto dipendente 
					d = new Dipendente();
					//STEP 2: Uso la maschera d'inserimento per dare all'oggetto neonato i valori negli attributi
					v.mascheraInserimento(d);
					//STEP 3: Inserisco l'oggetto popolato nella lista del DAO
					risultatoOp=dao.inserisci(d);
					//STEP 4: Stampi all'autente l'esito dell'operazione
				 	v.esitoOperazione(risultatoOp);	
				}
				break;
			case 2: 
				//STEP 1: Chiedo al DAO di darmi la lista da stamparmi
				dipendenti=dao.leggi();
				//STEP 2: Chiedo alla vista di stamparmi uno ad uno i dati dei dipendenti presi dalla lista.
				v.visualizza(dipendenti);
				break;
				
			}	
		} while (scelta<3);
	}

}
