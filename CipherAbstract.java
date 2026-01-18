package cipherpkg;

public abstract class CipherAbstract {
	protected char shiftChar(char c,int shift) {
		if (Character.isUpperCase(c)) {
            return (char) (((c - 'A' + shift) % 26) + 'A');
        } else if (Character.isLowerCase(c)) {
            return (char) (((c - 'a' + shift) % 26) + 'a');
        } else if (Character.isDigit(c)) {
            return (char) (((c - '0' + shift) % 10) + '0');
        } else {
            return c;
        }
	}
	
	abstract String encrypt(String text,int shift);
	abstract String decrypt(String text,int shift);
}