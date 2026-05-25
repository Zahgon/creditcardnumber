/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import java.io.Serial;

final class AccountNumberLastFour implements AccountNumber {

    @Serial
    private static final long serialVersionUID = -7012531091389412459L;

    private final AccountNumber panSecure;

    private final String last4;

    AccountNumberLastFour(final String rawAccountNumber) {
        // Make sure that the data between the last 4 and secure card information is consistent, so have
        // only one constructor that takes the whole card number.
        final AccountNumber accountNumberComplete = new AccountNumberComplete(rawAccountNumber);
        last4 = accountNumberComplete.getLastFourDigits();
        panSecure = accountNumberComplete.toSecureAccountNumber();
        accountNumberComplete.disposeRawData();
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
}
