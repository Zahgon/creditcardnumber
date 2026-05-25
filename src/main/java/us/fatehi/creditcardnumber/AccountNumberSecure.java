/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static java.util.Objects.requireNonNull;
import java.io.Serial;

final class AccountNumberSecure implements AccountNumber {

    @Serial
    private static final long serialVersionUID = 2002490292247684624L;

    private final CardBrand cardBrand;

    private final MajorIndustryIdentifier majorIndustryIdentifier;

    private final boolean passesLuhnCheck;

    private final int accountNumberLength;

    private final boolean isLengthValid;

    private final boolean isPrimaryAccountNumberValid;

    private final boolean isExceedsMaximumLength;

    /**
     * Captures secure information (metadata) that has no part of the actual account number in it.
     *
     * @param accountNumber Account number with metadata
     */
    AccountNumberSecure(final AccountNumber accountNumber) {
        this(requireNonNull(accountNumber, "No account number provided").getCardBrand(), accountNumber.getMajorIndustryIdentifier(), accountNumber.passesLuhnCheck(), accountNumber.getAccountNumberLength(), accountNumber.isLengthValid(), accountNumber.isPrimaryAccountNumberValid(), accountNumber.exceedsMaximumLength());
    }

    AccountNumberSecure(final CardBrand cardBrand, final MajorIndustryIdentifier majorIndustryIdentifier, final boolean passesLuhnCheck, final int accountNumberLength, final boolean isLengthValid, final boolean isPrimaryAccountNumberValid, final boolean isExceedsMaximumLength) {
        this.cardBrand = requireNonNull(cardBrand, "No card brand provided");
        this.majorIndustryIdentifier = requireNonNull(majorIndustryIdentifier, "No major indutry identifier provided");
        this.passesLuhnCheck = passesLuhnCheck;
        this.accountNumberLength = accountNumberLength;
        this.isLengthValid = isLengthValid;
        this.isPrimaryAccountNumberValid = isPrimaryAccountNumberValid;
        this.isExceedsMaximumLength = isExceedsMaximumLength;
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
