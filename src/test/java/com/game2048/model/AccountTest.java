package com.game2048.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @BeforeEach
    void setUp() {
        Account.clearAccounts();
    }

    @Test
    void testCreateAccountAndDefaults() {
        Account acc = Account.createAccount("Alice");
        assertNotNull(acc);
        assertEquals("Alice", acc.getUserName());
        assertEquals(0, acc.getScore());
    }

    @Test
    void testCreateAccountNullFallback() {
        Account acc = Account.createAccount(null);
        assertNotNull(acc);
        assertEquals("Guest", acc.getUserName());
    }

    @Test
    void testFindExistingAccountCaseInsensitive() {
        Account.createAccount("Bob");
        Account found = Account.findAccount("bob");
        assertNotNull(found);
        assertEquals("Bob", found.getUserName());
    }

    @Test
    void testFindNonExistentAccountReturnsNull() {
        Account found = Account.findAccount("UnknownPlayer");
        assertNull(found);
    }

    @Test
    void testAddToScore() {
        Account acc = Account.createAccount("Charlie");
        acc.addToScore(150);
        acc.addToScore(50);
        assertEquals(200, acc.getScore());
    }

    @Test
    void testUpdateHighScore() {
        Account acc = Account.createAccount("Diana");
        acc.setScore(100);

        acc.updateHighScore(50);
        assertEquals(100, acc.getScore(), "Score should not decrease on a lower high score");

        acc.updateHighScore(250);
        assertEquals(250, acc.getScore(), "Score should update when a new higher score is set");
    }

    @Test
    void testAccountCompareToHigherScoreFirst() {
        Account lowScoreAcc = new Account("Player1", 100);
        Account highScoreAcc = new Account("Player2", 500);

        // compareTo sort in descending order
        assertTrue(highScoreAcc.compareTo(lowScoreAcc) < 0);
        assertTrue(lowScoreAcc.compareTo(highScoreAcc) > 0);
    }
}
