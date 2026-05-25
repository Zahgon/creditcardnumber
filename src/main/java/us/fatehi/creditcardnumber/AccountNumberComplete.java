/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.left;
import static org.apache.commons.lang3.StringUtils.leftPad;
import static org.apache.commons.lang3.StringUtils.right;
import static org.apache.commons.lang3.StringUtils.rightPad;
import static org.apache.commons.lang3.StringUtils.trimToEmpty;
import static us.fatehi.creditcardnumber.AccountNumbers.parseAccountNumber;
import java.io.Serial;

final class AccountNumberComplete extends BaseRawData implements AccountNumber {

    @Serial
    private static final long serialVersionUID = -7012531091389412459L;

    // See https://www.iso.org/news/2016/11/Ref2146.html
    private static final int IIN_LEN = 8;

    private final DisposableStringData accountNumber;

    private final AccountNumber panSecure;

    AccountNumberComplete(final String rawAccountNumber) {
        super(requireNonNull(rawAccountNumber, "No raw account number provided"));
        final String accountNumberString = parseAccountNumber(trimToEmpty(rawAccountNumber));
        accountNumber = new DisposableStringData(accountNumberString);
        panSecure = AccountNumbers.secureAccountNumber(rawAccountNumber);
    }

    @Override
    public void dispose() {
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
    public boolean hasAccountNumber() {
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
