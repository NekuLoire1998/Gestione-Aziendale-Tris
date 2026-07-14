package gestioneAziendaAvanzato;

import java.util.ArrayList;
import java.util.Scanner;

public class Vista {
	public int leggiIntero(String messaggio) {
		System.out.println(messaggio);
		Scanner input=new Scanner(System.in);
		return Integer.parseInt(input.nextLine());
	}
	public String leggiStringa(String messaggio) {
		System.out.println(messaggio);
		Scanner input=new Scanner(System.in);
		return (input.nextLine());
	}
	public double leggiDecimale(String messaggio) {
		System.out.println(messaggio);
		Scanner input=new Scanner(System.in);
		return Double.parseDouble(input.nextLine());
	}
	public void mascheraInserimento(Dipendente d) {
		d.setNome(leggiStringa("Nome: "));
		d.setCognome(leggiStringa("Cognome: "));
		d.setData(leggiStringa("Data: "));
		d.setLuogo(leggiStringa("Luogo: "));
		d.setSesso(leggiStringa("Sesso: "));
		d.setRuolo(leggiStringa("Ruolo: "));
		d.setTitolo(leggiStringa("Titolo: "));
		d.setStipendio(leggiDecimale("Stipendio: "));
		if(d instanceof Manager){
			((Manager)d).setArea(leggiStringa("Area di responsabilità: "));
			if(d instanceof Dirigente);{
				((Dirigente)d).setLivello(leggiStringa("Livello Dirigente: "));
			}
		}

	}
	public void menu() {
		System.out.println("Ciao! Benvenuto nel menu:");
		System.out.println("1- Inserisci");
		System.out.println("2- Viusalizza");
		System.out.println("3- Esci");
	}
	public void menuDipendenti() {
		System.out.println("Cosa devi inserire?");
		System.out.println("1- Dipendente");
		System.out.println("2- Manager");
		System.out.println("3- Dirigente");
	}
	public void esitoOperazione(boolean risultatoOp) {
		if (risultatoOp) {
			System.out.println("Operazione avvenuta con successo! :D");
		} else {
			System.err.println("Operazione fallita... =(");
		}
	}
	public void schedaDipendente(Dipendente d) {
		System.out.println("---Scheda Dipendente---");
		System.out.println("Nome: "+d.getNome());
		System.out.println("Cognome: "+d.getCognome());
		System.out.println("Data di Nascita: "+d.getData());
		System.out.println("Luogo di Nascita: "+d.getLuogo());
		System.out.println("Sesso: "+d.getSesso());
		System.out.println("Ruolo: "+d.getRuolo());
		System.out.println("Titolo: "+d.getTitolo());
		System.out.println("Stipendio "+d.getStipendio());
		if (d instanceof Manager) {
			System.out.println("Area di responsabilità: "+((Manager)d).getArea());
			if (d instanceof Dirigente) {
				System.out.println("Livello dirigente: "+((Dirigente)d).getLivello());
			}
		}
	}
	public void visualizza(ArrayList<Dipendente> dipendenti) {
		for (Dipendente d:dipendenti) {
			schedaDipendente(d);
		}

	}
}
