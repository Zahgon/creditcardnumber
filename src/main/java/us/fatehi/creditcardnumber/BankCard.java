/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static us.fatehi.creditcardnumber.AccountNumbers.emptyAccountNumber;
import java.io.Serial;
import java.io.Serializable;

/**
 * Represents a bank card, and contains information about the card number, cardholder's name,
 * expiration date, and service code.
 */
public final class BankCard implements Serializable {

    @Serial
    private static final long serialVersionUID = 6253084852668206154L;

    private final AccountNumber pan;

    private final Name name;

    private final ExpirationDate expirationDate;

    private final ServiceCode serviceCode;

    /**
     * No bank card.
     */
    public BankCard() {
        this(null);
    }

    /**
     * Construct a bank card from the constituent parts.
     *
     * @param pan Primary account number
     */
    public BankCard(final AccountNumber pan) {
        this(pan, null);
    }

    /**
     * Construct a bank card from the constituent parts.
     *
     * @param pan Primary account number
     * @param expirationDate Card expiration date
     */
    public BankCard(final AccountNumber pan, final ExpirationDate expirationDate) {
        this(pan, expirationDate, null);
    }

    /**
     * Construct a bank card from the constituent parts.
     *
     * @param pan Primary account number
     * @param expirationDate Card expiration date
     * @param name Cardholder name
     */
    public BankCard(final AccountNumber pan, final ExpirationDate expirationDate, final Name name) {
        this(pan, expirationDate, name, null);
    }

    /**
     * Construct a bank card from the constituent parts.
     *
     * @param pan Primary account number
     * @param expirationDate Card expiration date
     * @param name Cardholder name
     * @param serviceCode Card service code
     */
    public BankCard(final AccountNumber pan, final ExpirationDate expirationDate, final Name name, final ServiceCode serviceCode) {
        if (pan != null) {
            this.pan = pan;
        } else {
            this.pan = emptyAccountNumber();
        }
        if (name != null) {
            this.name = name;
        } else {
            this.name = new Name();
        }
        if (expirationDate != null) {
            this.expirationDate = expirationDate;
        } else {
            this.expirationDate = new ExpirationDate();
        }
        if (serviceCode != null) {
            this.serviceCode = serviceCode;
        } else {
            this.serviceCode = new ServiceCode();
        }
    }

    /**
     * Gets the primary account number for the card.
     *
     * @return Primary account number.
     */
    public AccountNumber getAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the card expiration date.
     *
     * @return Card expiration date.
     */
    public ExpirationDate getExpirationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the cardholder's name.
     *
     * @return Cardholder's name.
     */
    public Name getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the serviceCode
     */
    public ServiceCode getServiceCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the primary account number for the card is available.
     *
     * @return True if the primary account number for the card is available.
     */
    public boolean hasAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the card expiration date is available.
     *
     * @return True if the card expiration date is available.
     */
    public boolean hasExpirationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the cardholder's name is available.
     *
     * @return True if the cardholder's name is available.
     */
    public boolean hasName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasServiceCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Whether the card has expired.
     *
     * @return True if the the card has expired.
     */
    public boolean isExpired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
