/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import java.util.Arrays;

public final class DisposableStringData implements CharSequence {

    private final char[] data;

    public DisposableStringData(final String data) {
        if (data != null) {
            this.data = data.toCharArray();
        } else {
            this.data = new char[0];
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char charAt(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wipes the data from memory. Following recommendations from the <a href=
     * "http://docs.oracle.com/javase/6/docs/technotes/guides/security/crypto/CryptoSpec.html#PBEEx">Java
     * Cryptography Architecture (JCA) Reference Guide</a> Also wipes raw data.
     */
    public void disposeData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets data if available, or returns null.
     *
     * @return Data if available, or null
     */
    public String getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether data is available.
     *
     * @return Whether data is available
     */
    public boolean hasData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CharSequence subSequence(final int start, final int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
