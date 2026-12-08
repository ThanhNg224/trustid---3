package vn.leeon.trustid.validators;

import java.util.regex.Pattern;

/** Checks field syntax only; it does not verify a document or interpret a date. */
public final class MrzInputFormat {
    private static final Pattern DATE = Pattern.compile("[0-9]{6}");
    private static final Pattern DOCUMENT_NUMBER = Pattern.compile("[A-Z0-9<]{9}");

    private MrzInputFormat() {}

    public static boolean isDate(CharSequence value) {
        return matches(DATE, value);
    }

    public static boolean isDocumentNumber(CharSequence value) {
        return matches(DOCUMENT_NUMBER, value);
    }

    private static boolean matches(Pattern pattern, CharSequence value) {
        return value != null && pattern.matcher(value.toString().trim()).matches();
    }
}
