package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*; 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ambienti.Stanza;
import attrezzi.Attrezzo;

class StanzaTest {
	
	 private Stanza stanza;
	    private Attrezzo spada;

	    @BeforeEach
	    void setUp() {
	        stanza = new Stanza("Aula");
	        spada = new Attrezzo("spada", 5);
	        stanza.addAttrezzo(spada);
	    }

	  @Test
	    void testGetAttrezzo() {
	        Attrezzo risultato = stanza.getAttrezzo("spada");
	        assertSame(spada, risultato);  // confronto per riferimento
	    }

	    @Test
	    void testHasAttrezzo() {
	        assertTrue(stanza.hasAttrezzo("spada"));
	    }

	    @Test
	    void testRemoveAttrezzo() {
	        stanza.removeAttrezzo(spada);
	        assertFalse(stanza.hasAttrezzo("spada"));
	    }
}
