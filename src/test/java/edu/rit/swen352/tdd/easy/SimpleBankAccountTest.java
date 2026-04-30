package edu.rit.swen352.tdd.easy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for the {@link SimpleBankAccount} component.
 */
class SimpleBankAccountTest {

    @Test
    @DisplayName("Test the no-arg constructor initializes balance to zero")
    void testConstructor() {
        SimpleBankAccount account = new SimpleBankAccount();
        assertEquals(0.0f, account.getBalance());
    }

    @Test
    @DisplayName("Test the constructor with initial balance")
    void testConstructorWithInitialBalance() {
        SimpleBankAccount account = new SimpleBankAccount(100.0f);
        assertEquals(100.0f, account.getBalance());
    }

    @Test
    @DisplayName("Test that constructor throws exception for negative initial balance")
    void testConstructorWithNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () -> new SimpleBankAccount(-50.0f));
    }

    @Test
    @DisplayName("Test getBalance returns the correct balance")
    void testGetBalance() {
        SimpleBankAccount account = new SimpleBankAccount(150.0f);
        assertEquals(150.0f, account.getBalance());
    }

    @Test
    @DisplayName("Test isAccountEmpty returns true for zero balance")
    void testIsAccountEmptyTrue() {
        SimpleBankAccount account = new SimpleBankAccount();
        assertTrue(account.isAccountEmpty());
    }

    @Test
    @DisplayName("Test isAccountEmpty returns false for non-zero balance")
    void testIsAccountEmptyFalse() {
        SimpleBankAccount account = new SimpleBankAccount(50.0f);
        assertFalse(account.isAccountEmpty());
    }

    @Test
    @DisplayName("Test deposit method adds amount to balance")
    void testDeposit() {
        SimpleBankAccount account = new SimpleBankAccount(100.0f);
        account.deposit(50.0f);
        assertEquals(150.0f, account.getBalance());
    }

    @Test
    @DisplayName("Test withdraw method subtracts amount from balance")
    void testWithdraw() {
        SimpleBankAccount account = new SimpleBankAccount(200.0f);
        account.withdraw(75.0f);
        assertEquals(125.0f, account.getBalance());
    }

    @Test
    @DisplayName("Test that withdraw method does not allow negative balance")
    void testWithdrawNegativeBalance() {
        SimpleBankAccount account = new SimpleBankAccount(50.0f);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(100.0f));
    }

    @Test
    @DisplayName("Test that deposit method does not allow negative amount")
    void testDepositNegativeAmount() {
        SimpleBankAccount account = new SimpleBankAccount(100.0f);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-20.0f));
    }

}
