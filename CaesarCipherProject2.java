package maincipher;

import java.util.Scanner;
import java.util.InputMismatchException;
import cipherpkg.CaesarCipher;

public class CaesarCipherProject2 {
    public static void main(String[] args) {
    	// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        CaesarCipher cipher = new CaesarCipher();

        int choice = 0;
        do {
            StringBuffer sh = new StringBuffer();
            StringBuffer customSh = new StringBuffer();
            StringBuffer decSh = new StringBuffer();

            try {
                System.out.println("--- Caesar Cipher Menu ---");
                System.out.println("1. Encryption");
                System.out.println("2. Decryption");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                    	System.out.print("Enter the sentence: ");
                        String input1 = sc.nextLine();
                        System.out.println("\n--- All Possible Shifts ---");
                        for (int shift = 1; shift <= 25; shift++) {
                            sh.setLength(0);
                            for (String word : input1.split("\\s")) {
                                if (word.isEmpty()) {
                                    sh.append(" ");
                                } else {
                                    sh.append(cipher.encrypt(word, shift)).append(" ");
                                }
                            }
                            System.out.println("Shift " + shift + ": " + sh.toString().trim());
                            Thread.sleep(2);
                        }
                        System.out.print("\nEnter custom shift value: ");
                        int customShift = sc.nextInt();
                        customSh.setLength(0);
                        for (String word : input1.split("\\s")) {
                            if (word.isEmpty()) {
                                customSh.append(" ");
                            } else {
                                customSh.append(cipher.encrypt(word, customShift)).append(" ");
                            }
                        }
                        System.out.printf("Custom Shift Result: %s\n\n", customSh.toString().trim());
                        break;

                    case 2:
                    	System.out.print("Enter the sentence: ");
                        String input2 = sc.nextLine();
                        System.out.print("\nEnter shift value used during encryption: ");
                        int decryptShift = sc.nextInt();
                        decSh.setLength(0);
                        for (String word : input2.split("\\s")) {
                            if (word.isEmpty()) {
                                decSh.append(" ");
                            } else {
                                decSh.append(cipher.decrypt(word, decryptShift)).append(" ");
                            }
                        }
                        System.out.printf("Decrypted Text: %s\n\n", decSh.toString().trim());
                        break;

                    case 3:
                    	System.out.println("Terminating every process...");
                        Thread.sleep(2);
                        System.out.print("Ending program");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
            } catch(InterruptedException e) {
            	System.out.println("Sleep interrupted");
            } catch (Exception e) {
                System.out.println("Something went wrong.");
                sc.nextLine();
            }
        } while (choice != 3);

        sc.close();
    }
}