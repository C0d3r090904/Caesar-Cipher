package cipherpkg;

public class CaesarCipher extends CipherAbstract {
	@Override
	public String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        int letterShift = ((shift % 26) + 26) % 26;
        int numShift = ((shift % 10) + 10) % 10;

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                result.append(shiftChar(c, letterShift));
            } else if (Character.isDigit(c)) {
                result.append(shiftChar(c, numShift));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String decrypt(String text, int shift) {
        return encrypt(text, -shift);
    }
}