package org.hit.backend.validation;

public final class ValidationConstants {

    private ValidationConstants() {
    }

    // =========================================================================
    // Password Rules
    // =========================================================================
    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 128;

    // =========================================================================
    // Name Rules
    // =========================================================================
    public static final int NAME_MIN_LENGTH = 1;
    public static final int NAME_MAX_LENGTH = 50;

    // =========================================================================
    // Email Rules
    // =========================================================================
    public static final int EMAIL_MAX_LENGTH = 255;
}
