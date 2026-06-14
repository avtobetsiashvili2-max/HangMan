import java.util.Scanner;

public class Main {



    public static void main(String[] args){


        HangmanGame hangmanGame=new HangmanGame();
// PLAY HANGMAN GAME !
        try (Scanner scanner=new Scanner(System.in)){
            System.out.println("Hangman Game ");
            System.out.println("Word To be guessed is: ");
            hangmanGame.getDisplay();


            while (!hangmanGame.isLose()&&!hangmanGame.isWin()){



                String user= scanner.nextLine();

                while (user.length() != 1 || user.matches("[^A-Za-z]")) {
                    System.out.println("Invalid! Write only one letter, no special chars.");
                    user = scanner.nextLine();
                }
                hangmanGame.guess(user);


            }
            if (hangmanGame.isWin()) System.out.println("\nYou win.");





        }


    }



}
