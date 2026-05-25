/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static org.apache.commons.lang3.StringUtils.trimToEmpty;
import java.security.Key;
import javax.crypto.Cipher;

public final class AccountNumbers {

    private static final AccountNumber ACCOUNT_NUMBER_EMPTY = new AccountNumberEmpty();

    /**
     * Return a an account number, metadata stored in memory, and the last 4 digits of the card number
     * if available.
     *
     * @param accountNumber Primary account number
     * @return Account number with last 4 digits and metadata or other secure account number
     */
    public static AccountNumber accountNumberLastFour(final AccountNumber accountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the primary account number of the bank card. Can accept card numbers with spaces or
     * dashes. Store only the last digits, and account number metadata.
     *
     * @param rawAccountNumber Raw primary account number
     * @return Account number with last 4 digits and metadata or other secure account number
     */
    public static AccountNumber accountNumberLastFour(final String rawAccountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the complete account number.
     *
     * @param accountNumber Primary account number
     * @param key
     * @return Complete account number
     */
    public static AccountNumber completeAccountNumber(final AccountNumber accountNumber, final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the primary account number of the bank card. Can accept card numbers with spaces or
     * dashes.
     *
     * @param rawAccountNumber Raw primary account number.
     * @return Complete account number
     */
    public static AccountNumber completeAccountNumber(final String rawAccountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a missing account number.
     */
    public static AccountNumber emptyAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Since insecure account numbers can mutate and become secure by calling dispose(), there are no
     * equals(...) and hashCode() methods provided. Use this method to check if two instances are
     * equal at a given point of time.
     *
     * @param pan1 First account number to compare
     * @param pan2 Second account number to compare
     * @return If the two account numbers are available, and those are equal
     */
    public static boolean equals(final AccountNumber pan1, final AccountNumber pan2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a sealed account number, with a cryptographically sealed account number and metadata
     * stored in memory. If this is not possible, return a secure version of the account number.
     *
     * @param accountNumber Primary account number
     * @param cipher Cipher to seal the account number
     * @return Sealed account number or other secure account number
     */
    public static AccountNumber sealedAccountNumber(final AccountNumber accountNumber, final Cipher cipher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the primary account number of the bank card. Can accept card numbers with spaces or
     * dashes. Store cryptograhically sealed account number and metadata.
     *
     * @param rawAccountNumber Raw primary account number.
     * @param cipher Cipher to seal the account number.
     * @return Sealed account number or other secure account number
     */
    public static AccountNumber sealedAccountNumber(final String rawAccountNumber, final Cipher cipher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a secure account number, with only metadata stored in memory.
     *
     * @param accountNumber Primary account number
     * @return Secure account number
     */
    public static AccountNumber secureAccountNumber(final AccountNumber accountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the primary account number of the bank card. Can accept card numbers with spaces or
     * dashes. Store only account number metadata.
     *
     * @param rawAccountNumber Raw primary account number
     * @return Secure account number
     */
    public static AccountNumber secureAccountNumber(final String rawAccountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String parseAccountNumber(final String rawAccountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean passesLuhnCheck(final String accountNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AccountNumbers() {
        // Prevent instantiation
    }
}
