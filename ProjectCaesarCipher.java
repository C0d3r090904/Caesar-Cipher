package maincipher;

import java.util.Scanner;
import java.util.InputMismatchException;
import cipherpkg.CaesarCipher;

public class ProjectCaesarCipher {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        CaesarCipher cipher = new CaesarCipher();

        int choice = 0;
        do {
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
                            System.out.println("Shift " + shift + ": " + cipher.encrypt(input1, shift));
                            Thread.sleep(1);
                        }
                        System.out.print("\nEnter custom shift value: ");
                        int customShift = sc.nextInt();
                        System.out.printf("Custom Shift Result: %s\n\n", cipher.encrypt(input1, customShift));
                        break;

                    case 2:
                    	System.out.print("Enter the sentence: ");
                        String input2 = sc.nextLine();
                        System.out.print("\nEnter shift value used during encryption: ");
                        int decryptShift = sc.nextInt();
                        System.out.printf("Decrypted Text: %s\n\n", cipher.decrypt(input2, decryptShift));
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