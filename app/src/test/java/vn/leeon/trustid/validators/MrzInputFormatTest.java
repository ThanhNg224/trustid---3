package vn.leeon.trustid.validators;

import org.junit.Test;

public class MrzInputFormatTest {
    @Test
    public void datesRequireExactlySixAsciiDigits() {
        MrzInputFormatCases.datesRequireExactlySixAsciiDigits();
    }

    @Test
    public void documentNumbersRequireExactlyNineMrzCharacters() {
        MrzInputFormatCases.documentNumbersRequireExactlyNineMrzCharacters();
    }
}
