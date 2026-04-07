package it.uniroma3.diadia;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import attrezzi.Attrezzo;
import giocatore.Giocatore;

class GiocatoreTest {

    private Giocatore giocatore;
    private Attrezzo spada;

    @BeforeEach
    void setUp() {
        giocatore = new Giocatore();
        spada = new Attrezzo("spada", 5);
    }

    @Test
    void testCfuIniziali() {
        assertEquals(20, giocatore.getCfu());
    }

    @Test
    void testAddAttrezzo() {
        assertTrue(giocatore.addAttrezzo(spada));
    }

    @Test
    void testHasAttrezzo() {
        giocatore.addAttrezzo(spada);
        assertTrue(giocatore.hasAttrezzo("spada"));
    }

    @Test
    void testGetAttrezzo() {
        giocatore.addAttrezzo(spada);
        Attrezzo risultato = giocatore.getAttrezzo("spada");
        assertSame(spada, risultato);  // stessa istanza
    }

    @Test
    void testRemoveAttrezzo() {
        giocatore.addAttrezzo(spada);
        Attrezzo rimosso = giocatore.removeAttrezzo("spada");
        assertSame(spada, rimosso);
        assertFalse(giocatore.hasAttrezzo("spada"));
    }
}
