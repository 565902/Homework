package diadia;


import java.util.Scanner;

import ambienti.Stanza;
import attrezzi.Attrezzo;
import giocatore.Giocatore;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il letodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 *         (da un'idea di Michael Kolling and David J. Barnes) 
 *          
 * @version base
 */

public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

	private Partita partita;
	private IOConsole io;

	public DiaDia(IOConsole io) {
		this.io = io;
		this.partita = new Partita(io);
	}

	public void gioca() {
		String istruzione; 
		Scanner scannerDiLinee;

		System.out.println(MESSAGGIO_BENVENUTO);
		scannerDiLinee = new Scanner(System.in);		
		do		
			istruzione = scannerDiLinee.nextLine();
		while (!processaIstruzione(istruzione));
	}   


	/**
	 * Processa una istruzione 
	 *
	 * @return true se l'istruzione e' eseguita e il gioco continua, false altrimenti
	 */
	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);

		if (comandoDaEseguire.getNome().equals("fine")) {
			this.fine(); 
			return true;
		} else if (comandoDaEseguire.getNome().equals("vai"))
			this.vai(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("aiuto"))
			this.aiuto();
		else if (comandoDaEseguire.getNome().equals("prendi"))
			this.prendi(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("posa"))
			this.posa(comandoDaEseguire.getParametro());
		else
			io.mostraMessaggio("Comando sconosciuto!");
		if (this.partita.vinta()) {
			io.mostraMessaggio("Hai vinto!");
			return true;
		} else
			return false;
	}   

	// implementazioni dei comandi dell'utente:

	/**
	 * Stampa informazioni di aiuto.
	 */
	private void aiuto() {
		for(int i=0; i< elencoComandi.length; i++) 
			io.mostraMessaggio(elencoComandi[i]+" ");
		
	}

	/**
	 * Cerca di andare in una direzione. Se c'e' una stanza ci entra 
	 * e ne stampa il nome, altrimenti stampa un messaggio di errore
	 */
	private void vai(String direzione) {
		if(direzione==null)
			io.mostraMessaggio("Dove vuoi andare ?");
		Stanza prossimaStanza = null;
		prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);
		if (prossimaStanza == null)
			io.mostraMessaggio("Direzione inesistente");
		else {
			this.partita.setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getGiocatore().getCfu();
			this.partita.getGiocatore().setCfu(cfu -1);
		}
		io.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
	}

	/**
	 * Comando "Fine".
	 */
	private void fine() {
		io.mostraMessaggio("Grazie di aver giocato!");  // si desidera smettere
	}
	
	/**
	 * Comando "prendi"
	 */
	
	private void prendi(String nome) {
		if(nome==null) {
			io.mostraMessaggio("Quale attrezzo vuoi prendere?");	
			return;
		}
		Stanza stanzaCorrente = null;
		stanzaCorrente = this.partita.getStanzaCorrente();
		Giocatore giocatore = null;
		Attrezzo attrezzo = null;
		giocatore = this.partita.getGiocatore();
		if(stanzaCorrente.hasAttrezzo(nome)) {
			attrezzo = stanzaCorrente.getAttrezzo(nome);
			stanzaCorrente.removeAttrezzo(attrezzo);
			giocatore.addAttrezzo(attrezzo);
			
		}else {
			io.mostraMessaggio("Attrezzo inesistente");
		}
		
		io.mostraMessaggio(stanzaCorrente.getDescrizione());
	
		
		
	}
	
	/**
	 * Comando "posa"
	 */
	private void posa(String nome) {
		if(nome==null) {
			io.mostraMessaggio("Quale attrezzo vuoi posare?");
			return;
		}
		Stanza stanzaCorrente = null;
		stanzaCorrente = this.partita.getStanzaCorrente();
		Giocatore giocatore = null;
		Attrezzo attrezzo = null;
		giocatore = this.partita.getGiocatore();
		if(giocatore.hasAttrezzo(nome)) {
			attrezzo = giocatore.getAttrezzo(nome);
			giocatore.removeAttrezzo(nome);
			stanzaCorrente.addAttrezzo(attrezzo);
		}else {
			io.mostraMessaggio("Attrezzo inesistente");
		}
		io.mostraMessaggio(stanzaCorrente.getDescrizione());
		
	}

	public static void main(String[] argc) {
		IOConsole io = new IOConsole();
		DiaDia gioco = new DiaDia(io);
		gioco.gioca();
	}
}
