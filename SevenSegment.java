import java.util.Scanner;

public class SevenSegment {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String binaryString = "";
        boolean isValid = false;

        while (true) {
            isValid = false;

            while (!isValid) {
                System.out.print("Enter an 8-bit binary string: ");
                binaryString = scanner.nextLine();

                if (binaryString.length() == 8) {
                    boolean onlyZerosAndOnes = true;

                    for (int index = 0; index < 8; index++) {
                        char characters = binaryString.charAt(index);

                        if (characters != '0' && characters != '1') {
                            onlyZerosAndOnes = false;
                        }
                    }
                    if (onlyZerosAndOnes == true) {
                        isValid = true;
                    } else {
                        System.out.println("Invalid input. Contains characters other than 0 and 1.\n");
                    }
                } else {
                    System.out.println("Invalid input. Please enter exactly 8 characters.\n");
                }
            }

            char[][] display = new char[5][4];

            for (int row = 0; row < display.length; row++) {
                for (int column = 0; column < display[row].length; column++) {
                    display[row][column] = ' ';
                }
            }
            if (binaryString.charAt(0) == '1') {
                for (int column = 0; column < 4; column++) {
                    display[0][column] = '#';
                }
            }
            if (binaryString.charAt(1) == '1') {
                display[1][3] = '#';
            }
            if (binaryString.charAt(2) == '1') {
                display[3][3] = '#';
            }

            if (binaryString.charAt(3) == '1') {
                for (int column = 0; column < 4; column++) {
                    display[4][column] = '#';
                }
            }

            if (binaryString.charAt(4) == '1') {
                display[3][0] = '#';
            }

            if (binaryString.charAt(5) == '1') {
                display[1][0] = '#';
            }

            if (binaryString.charAt(6) == '1') {
                for (int column = 0; column < 4; column++) {
                    display[2][column] = '#';
                }
            }

            if (binaryString.charAt(7) == '1') {
                display[4][3] = '.';
            }

            for (int row = 0; row < display.length; row++) {
                for (int column = 0; column < display[row].length; column++) {
                    System.out.print(display[row][column]);
                }
                System.out.println();
            }

            System.out.println();
            System.out.print("Do you want to try again? (yes/no): ");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("no")) {
                break;
            }
        }
    }
}
