package test;

import Dominio.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtenteTest {

    @Test
    void testCostruttoreValido() {
        Utente u = new Utente("Mario Rossi", "mario@esempio.com");
        assertEquals("Mario Rossi", u.getNome());
        assertEquals("mario@esempio.com", u.getEmail()); // dovrebbe essere lowercase
        assertTrue(u.getId() > 0); // ID deve essere assegnato
    }

    @Test
    void testEmailMinuscola() {
        Utente u = new Utente("Luigi", "LUIGI@EMAIL.IT");
        assertEquals("luigi@email.it", u.getEmail());
    }

    @Test
    void testToString() {
        Utente u = new Utente("Anna", "anna@example.com");
        String s = u.toString();
        assertTrue(s.contains("Anna"));
        assertTrue(s.contains("anna@example.com"));
    }

    @Test
    void testEquals() {
        Utente u1 = new Utente("Test1", "test@dominio.com");
        Utente u2 = new Utente("Test2", "TEST@DOMINIO.COM");
        assertEquals(u1, u2); // stessa email, case insensitive
    }

    @Test
    void testNotEquals() {
        Utente u1 = new Utente("A", "a@email.com");
        Utente u2 = new Utente("B", "b@email.com");
        assertNotEquals(u1, u2);
    }

    @Test
    void testCostruttoreNomeVuoto() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            new Utente("   ", "test@x.com");
        });
        assertEquals("Il nome non può essere vuoto.", ex.getMessage());
    }

    @Test
    void testCostruttoreEmailInvalida() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Utente("Nome", "senza-at");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Utente("Nome", "   ");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Utente("Nome", null);
        });
    }
}