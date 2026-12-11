import java.util.Scanner;

public class AsciiArtRenderer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter drawing character:");
        char characters = input.next().charAt(0);
        
        char[][] arrayOfCharacters = new char[9][9];

        for (int row = 0; row < arrayOfCharacters.length; row++) {
            for (int column = 0; column < arrayOfCharacters[row].length; column++) {
                arrayOfCharacters[row][column] = ' ';
            }
        }

        arrayOfCharacters[0][4] = characters;

        arrayOfCharacters[1][3] =  characters;
        arrayOfCharacters[1][4] =  characters;
        arrayOfCharacters[1][5] =  characters;

        arrayOfCharacters[2][2] =  characters;
        arrayOfCharacters[2][3] =  characters;
        arrayOfCharacters[2][4] =  characters;
        arrayOfCharacters[2][5] =  characters;
        arrayOfCharacters[2][6] =  characters;

        arrayOfCharacters[3][1] =  characters;
        arrayOfCharacters[3][2] =  characters;
        arrayOfCharacters[3][3] =  characters;
        arrayOfCharacters[3][4] =  characters;
        arrayOfCharacters[3][5] =  characters;
        arrayOfCharacters[3][6] =  characters;
        arrayOfCharacters[3][7] =  characters;

        arrayOfCharacters[4][0] =  characters;
        arrayOfCharacters[4][1] =  characters;
        arrayOfCharacters[4][2] =  characters;
        arrayOfCharacters[4][3] =  characters;
        arrayOfCharacters[4][4] =  characters;
        arrayOfCharacters[4][5] =  characters;
        arrayOfCharacters[4][6] =  characters;
        arrayOfCharacters[4][7] =  characters;
        arrayOfCharacters[4][8] =  characters;

        arrayOfCharacters[5][1] =  characters;
        arrayOfCharacters[5][2] =  characters;
        arrayOfCharacters[5][3] =  characters;
        arrayOfCharacters[5][4] =  characters;
        arrayOfCharacters[5][5] =  characters;
        arrayOfCharacters[5][6] =  characters;
        arrayOfCharacters[5][7] =  characters;

        arrayOfCharacters[6][2] =  characters;
        arrayOfCharacters[6][3] =  characters;
        arrayOfCharacters[6][4] =  characters;
        arrayOfCharacters[6][5] =  characters;
        arrayOfCharacters[6][6] =  characters;

        arrayOfCharacters[7][3] =  characters;
        arrayOfCharacters[7][4] =  characters;
        arrayOfCharacters[7][5] =  characters;

        arrayOfCharacters[8][4] =  characters;

        for (int row = 0; row < arrayOfCharacters.length; row++) {
            for (int column = 0; column < arrayOfCharacters[row].length; column++) {
                System.out.print(arrayOfCharacters[row][column]);
            }
            System.out.println();
        }
    }
}
