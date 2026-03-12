package org.hit.backend.validation;

import java.util.regex.Pattern;

public final class ValidationPatterns {

    private ValidationPatterns() {
    }

    // =========================================================================
    // Password Pattern
    // At least 1 uppercase, 1 lowercase, 1 digit, 1 special character
    // =========================================================================
    public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$";
    public static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);

    // =========================================================================
    // Name Pattern
    // Only letters, spaces, hyphens, and apostrophes (for names like O'Brien)
    // =========================================================================
    public static final String NAME_REGEX = "^[\\p{L}\\s'-]+$";
    public static final Pattern NAME_PATTERN = Pattern.compile(NAME_REGEX);

    // =========================================================================
    // Email Pattern (RFC 5322 simplified)
    // =========================================================================
//    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
//    public static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
}
