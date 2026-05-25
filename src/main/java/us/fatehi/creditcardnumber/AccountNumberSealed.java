/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.trimToEmpty;
import static us.fatehi.creditcardnumber.AccountNumbers.parseAccountNumber;
import java.io.IOException;
import java.io.Serial;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.SealedObject;

final class AccountNumberSealed implements AccountNumber {

    @Serial
    private static final long serialVersionUID = -7012531091389412459L;

    private final SealedObject accountNumber;

    private final AccountNumber panSecure;

    AccountNumberSealed(final String rawAccountNumber, final Cipher cipher) {
        requireNonNull(rawAccountNumber, "No raw account number provided");
        requireNonNull(cipher, "No cipher provided");
        final String accountNumberString = parseAccountNumber(trimToEmpty(rawAccountNumber));
        try {
            accountNumber = new SealedObject(accountNumberString, cipher);
        } catch (final Exception e) {
            throw new RuntimeException("Cannot created sealed account number", e);
        }
        panSecure = AccountNumbers.secureAccountNumber(rawAccountNumber);
    }

    @Override
    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void disposeRawData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exceedsMaximumLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getAccountNumberLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CardBrand getCardBrand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIssuerIdentificationNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLastFourDigits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MajorIndustryIdentifier getMajorIndustryIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRawData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRawData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLengthValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPrimaryAccountNumberValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean passesLuhnCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccountNumber toSecureAccountNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    AccountNumber toCompleteAccountNumber(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
