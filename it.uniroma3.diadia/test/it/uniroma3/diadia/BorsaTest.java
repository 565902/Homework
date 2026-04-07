package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import attrezzi.Attrezzo;
import giocatore.Borsa;

class BorsaTest {

    private Borsa borsa;
    private Attrezzo spada;
    private Attrezzo scudo;

    @BeforeEach
    void setUp() {
        borsa = new Borsa(10);
        spada = new Attrezzo("spada", 5);
        scudo = new Attrezzo("scudo", 3);
    }

    @Test
    void testAddAttrezzo() {
        assertTrue(borsa.addAttrezzo(spada));
    }

    @Test
    void testGetAttrezzo() {
        borsa.addAttrezzo(spada);
        Attrezzo risultato = borsa.getAttrezzo("spada");
        assertSame(spada, risultato);  // senza equals
    }

    @Test
    void testHasAttrezzo() {
        borsa.addAttrezzo(spada);
        assertTrue(borsa.hasAttrezzo("spada"));
    }

    @Test
    void testRemoveAttrezzo() {
        borsa.addAttrezzo(spada);
        Attrezzo rimosso = borsa.removeAttrezzo("spada");
        assertSame(spada, rimosso);
        assertFalse(borsa.hasAttrezzo("spada"));
    }

    @Test
    void testPesoMaxSuperato() {
        Attrezzo pesante = new Attrezzo("martello", 20);
        assertFalse(borsa.addAttrezzo(pesante));
    }

    @Test
    void testIsEmpty() {
        assertTrue(borsa.isEmpty());
        borsa.addAttrezzo(spada);
        assertFalse(borsa.isEmpty());
    }
}