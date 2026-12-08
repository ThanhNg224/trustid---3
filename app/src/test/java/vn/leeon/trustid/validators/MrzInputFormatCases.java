package vn.leeon.trustid.validators;

public final class MrzInputFormatCases {
    static void datesRequireExactlySixAsciiDigits() {
        check(MrzInputFormat.isDate(" 000000 "), true, "trim six ASCII digits");
        check(MrzInputFormat.isDate("prefix000000"), false, "reject a date with a text prefix");
        check(MrzInputFormat.isDate("0000000"), false, "reject an overlong date");
        check(MrzInputFormat.isDate("00000"), false, "reject a short date");
        check(MrzInputFormat.isDate("００００００"), false, "reject full-width date digits");
        check(MrzInputFormat.isDate(null), false, "reject a null date");
    }

    static void documentNumbersRequireExactlyNineMrzCharacters() {
        check(MrzInputFormat.isDocumentNumber(" ABC12<<34 "), true, "trim a complete MRZ field");
        check(MrzInputFormat.isDocumentNumber("PREFIXABC12<<34"), false, "reject an overlong MRZ field");
        check(MrzInputFormat.isDocumentNumber("abc12<<34"), false, "reject lowercase MRZ letters");
        check(MrzInputFormat.isDocumentNumber("ABC12-<34"), false, "reject punctuation in an MRZ field");
        check(MrzInputFormat.isDocumentNumber(""), false, "reject an empty MRZ field");
        check(MrzInputFormat.isDocumentNumber(null), false, "reject a null MRZ field");
    }
    public static void main(String[] args) {
        datesRequireExactlySixAsciiDigits();
        documentNumbersRequireExactlyNineMrzCharacters();
        System.out.println("MRZ syntax: 12 synthetic cases passed.");
    }

    private static void check(boolean actual, boolean expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + " expected " + expected);
        }
    }
}
