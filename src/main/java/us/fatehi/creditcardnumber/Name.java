/*
 *
 * Credit Card Number
 * https://github.com/sualeh/credit_card_number
 * Copyright (c) 2014-2026, Sualeh Fatehi.
 *
 */
package us.fatehi.creditcardnumber;

import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.apache.commons.lang3.StringUtils.trimToEmpty;
import static org.apache.commons.text.WordUtils.capitalizeFully;
import java.io.Serial;
import java.io.Serializable;
import org.apache.commons.lang3.StringUtils;

/**
 * Parses and represents the cardholder's name.
 */
public final class Name extends BaseRawData implements Serializable {

    @Serial
    private static final long serialVersionUID = 6735627336462134892L;

    private final String firstName;

    private final String lastName;

    /**
     * No name.
     */
    public Name() {
        this(null);
    }

    /**
     * Name from raw magnetic track data.
     *
     * @param rawName Raw magnetic track data for name.
     */
    public Name(final String rawName) {
        super(rawName);
        final String[] splitName = trimToEmpty(rawName).split("/");
        firstName = name(splitName, 1);
        lastName = name(splitName, 0);
    }

    /**
     * Name from first and last.
     *
     * @param firstName First name.
     * @param lastName Last name.
     */
    public Name(final String firstName, final String lastName) {
        super(null);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * See java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See us.fatehi.creditcardnumber.RawData#exceedsMaximumLength()
     */
    @Override
    public boolean exceedsMaximumLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the first name.
     *
     * @return First name.
     */
    public String getFirstName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the full name.
     *
     * @return full name.
     */
    public String getFullName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the last name.
     *
     * @return Last name.
     */
    public String getLastName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the first name is available.
     *
     * @return True if the first name is available.
     */
    public boolean hasFirstName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the full name (first and last) is available.
     *
     * @return True if the full name is available.
     */
    public boolean hasFullName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the last name is available.
     *
     * @return True if the last name is available.
     */
    public boolean hasLastName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the name (either first or last) is available.
     *
     * @return True if the name is available.
     */
    public boolean hasName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See java.lang.Object#toString()
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String name(final String[] splitName, final int position) {
        String name;
        if (splitName.length > position) {
            name = capitalizeFully(trimToEmpty(splitName[position]), new char[] { '.', '\'', ' ' });
        } else {
            name = "";
        }
        return name;
    }
}
