import java.util.Arrays;
import java.util.Random;


public class HangmanGame {




    int count=0;



    String [] words={"woman","computer","door","cat","house","irritating","seven","king","joy","absolute"};


    int random=new Random().nextInt(words.length);
    String tobeGuessed=words[random];
    String [] hidden=new String[tobeGuessed.length()];
    char [] charray=tobeGuessed.toCharArray();



    {creatingHidden();}





    void creatingHidden(){
        for (int i = 0; i <tobeGuessed.length() ; i++) {
            hidden[i]="-";

        }
    }



    void changeAndShowHidden(String ch){

        int CorrectLetterIndex;



    CorrectLetterIndex=tobeGuessed.indexOf(ch);


//indexOf always returns first occurrence of a letter in a word.We need to take all occurrence of a letter from the word.
        while (CorrectLetterIndex >= 0) {
            hidden[CorrectLetterIndex]=ch;
            CorrectLetterIndex = tobeGuessed.indexOf(ch, CorrectLetterIndex + 1);


        }


        for(String letter:hidden){
            System.out.print(letter);
        }



    }
    void  showHidden(){
        for(String letter:hidden){
            System.out.print(letter);
        }
    }




     void getDisplay(){



        for (int i=0;i<tobeGuessed.length();i++){
            System.out.print("-");
        }
         System.out.println("\nGuess a letter.");
     }


     void guess(String ch){






         //if hidden already contains ch, computer will not count it as correct again.
         if (tobeGuessed.toLowerCase().contains(ch.toLowerCase())&&!Arrays.asList(hidden).contains(ch)){

             System.out.println("Correct!");




             System.out.println("Ok, now the word is: ");

         changeAndShowHidden(ch);


         }


         else {
             count++;
             if (count<6){
                 System.out.println("Wrong letter !");
                 showHidden();

                 }
             else {

                 if (isLose()){
                     System.out.println("You lose.");
                     System.out.println("Word was: "+tobeGuessed+".");

                 }}}
     }


    boolean isLose(){
        return count==6;
    }

    boolean isWin(){


            return !Arrays.asList(hidden).contains("-");



    }

}
