package gestioneAziendaAvanzato;


public class Manager extends Dipendente{
		private String area;

		public String getArea() {
			return area;
		}

		public void setArea(String area) {
			this.area = area;
		}

		public Manager(int id, String nome, String cognome, String luogo, String data, String sesso, String ruolo,
				String titolo, double stipendio, String area) {
			super(id, nome, cognome, luogo, data, sesso, ruolo, titolo, stipendio);
			this.area = area;
		}
		public Manager() {
		}

		@Override
		public String toString() {
			return "Manager [area=" + area + "]";
		}

	}


