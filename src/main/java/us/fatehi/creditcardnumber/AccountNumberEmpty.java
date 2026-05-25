package us.fatehi.creditcardnumber;

import java.io.Serial;

final class AccountNumberEmpty implements AccountNumber {

    @Serial
    private static final long serialVersionUID = 3873941867937638049L;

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
