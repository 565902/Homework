package it.uniroma3.diadia;





import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import diadia.IOConsole;
import diadia.Partita;

class PartitaTest {

    private Partita partita;
    private IOConsole io;

    @BeforeEach
    void setUp() {
        io = new IOConsole();
        partita = new Partita(io);
    }

    @Test
    void testStanzaIniziale() {
        assertEquals(partita.getLabirinto().getStanzaIniziale(), partita.getStanzaCorrente());
    }

    @Test
    void testVinta() {
        partita.setStanzaCorrente(partita.getLabirinto().getStanzaFinale());
        assertTrue(partita.vinta());
    }

    @Test
    void testIsFinitaPerCFU() {
        partita.getGiocatore().setCfu(0);
        assertTrue(partita.isFinita());
    }

    @Test
    void testSetFinita() {
        partita.setFinita();
        assertTrue(partita.isFinita());
    }
}
