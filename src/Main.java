import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String filePath = "word.txt";
        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = reader.readLine()) != null){
                words.add(line.trim());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Could not find file...");
        }catch(Exception e){
            System.out.println("Something Went Wrong...");
        }

        Random rand = new Random();

        String word = words.get(rand.nextInt(words.size()));

        System.out.println(word);



        word = word.toLowerCase();

        Scanner sc = new Scanner(System.in);

        ArrayList<Character> wordSet = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordSet.add('_');
        }

        System.out.println();
        System.out.println("*_*_*_*_*_*_*_**_**_**_*_**_*_*_*_*_*_*_*_**_**_**_*_**_**_*_*_*_*_**_**_**_*_**_*");
        System.out.println("                        Welcome to Hangman!");
        System.out.println("*_*_*_*_*_*_*_**_**_**_*_**_*_*_*_*_*_*_*_**_**_**_*_**_**_*_*_*_*_**_**_**_*_**_*");
        System.out.println();System.out.println();System.out.println();

        while (wrongGuesses != 6) {
            System.out.print(getHangmanPicture(wrongGuesses));

            System.out.print("Word: ");

            for (char ch : wordSet) {
                System.out.print(ch + " ");
            }
            System.out.println();

            System.out.println("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!\n");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        wordSet.set(i, guess);
                    }
                }

                if(!wordSet.contains('_')){
                    System.out.println(getHangmanPicture(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                System.out.println("Wrong guess!\n");
                wrongGuesses++;
            }

        }

        if(wrongGuesses == 6){
            System.out.println(getHangmanPicture(wrongGuesses));
            System.out.println("Game Over You Lost a Game!");
            System.out.println("The word was: " + word);
        }

        sc.close();

    }
    static String getHangmanPicture(int wordGuesses) {
        return switch (wordGuesses) {
            case 0 -> """
                    
                    """;
            case 1 -> """

                       O


                    """;
            case 2 -> """

                       O
                       |

                    """;
            case 3 -> """

                       O
                      /|

                    """;
            case 4 -> """

                       O
                      /|\\

                    """;
            case 5 -> """

                       O
                      /|\\
                      /


                    """;
            case 6 -> """

                       O
                      /|\\
                      / \\

                    """;

            default -> """



                    """;
        };
    }
}