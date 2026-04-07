package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ambienti.Labirinto;
import ambienti.Stanza;

class LabirintoTest {

    private Labirinto labirinto;

    @BeforeEach
    void setUp() {
        labirinto = new Labirinto();
    }

    @Test
    void testStanzaIniziale() {
        assertEquals("Atrio", labirinto.getStanzaIniziale().getNome());
    }

    @Test
    void testStanzaFinale() {
        assertEquals("Biblioteca", labirinto.getStanzaFinale().getNome());
    }

    @Test
    void testCollegamentiStanze() {
        Stanza atrio = labirinto.getStanzaIniziale();
        Stanza biblioteca = labirinto.getStanzaFinale();

        // controlla collegamenti Atrio -> Biblioteca
        assertSame(biblioteca, atrio.getStanzaAdiacente("nord"));

        // controlla collegamenti Atrio -> Aula N11
        Stanza aulaN11 = atrio.getStanzaAdiacente("est");
        assertEquals("Aula N11", aulaN11.getNome());

        // controlla collegamenti Atrio -> Aula N10
        Stanza aulaN10 = atrio.getStanzaAdiacente("sud");
        assertEquals("Aula N10", aulaN10.getNome());
    }

    @Test
    void testAttrezziInStanze() {
        Stanza atrio = labirinto.getStanzaIniziale();
        Stanza aulaN10 = atrio.getStanzaAdiacente("sud");

        // Atrio contiene "osso"
        assertTrue(atrio.hasAttrezzo("osso"));

        // Aula N10 contiene "lanterna"
        assertTrue(aulaN10.hasAttrezzo("lanterna"));
    }
}