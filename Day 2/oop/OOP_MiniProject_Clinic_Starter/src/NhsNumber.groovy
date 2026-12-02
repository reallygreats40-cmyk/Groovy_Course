// NhsNumber.groovy
// STEP 2. Helper methods for NHS numbers: 10 digits, the last being a
// Modulus 11 check digit.
class NhsNumber {

    // TODO 2.1: remove all spaces, so '999 186 0916' becomes '9991860916'.
    //           Return null when raw is null. Hint: raw?.replaceAll(/\s+/, '')
    static String clean(String raw) {
        raw
    }

    // TODO 2.2: return true only when the cleaned number is valid:
    //   a) it must match /\d{10}/ (exactly 10 digits)
    //   b) multiply each of the first 9 digits by a weight: 10, 9, 8 ... 2,
    //      and add the results (use a for loop; (n[i] as int) gives a digit)
    //   c) check = 11 - (sum % 11); if check is 11, use 0; if it is 10,
    //      the number is invalid
    //   d) the number is valid when check equals the 10th digit
    static boolean isValid(String raw) {
        false
    }

    // TODO 2.3: return '*** *** ' followed by the last four digits.
    //           Hint: clean(raw)[-4..-1]
    static String mask(String raw) {
        ''
    }
}
