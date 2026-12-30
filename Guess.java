import java.util.Scanner;
public class Guess {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        int guessesLeft = 10;
        int number = randomNumber();
        int guess = 0;
        boolean outcome = false;

        String proceed = "";

        while(true){
         while (guessesLeft >= 1){
                System.out.println("Guess a number between 1 & 1000: ");
                guess = scanner.nextInt();
                if (guess < number) {
                System.out.println("Too low!");
                guessesLeft--;
                System.out.println(guessesLeft + " guesses left.");
        }
                if (guess > number){
                System.out.println("Too high!");
                guessesLeft--;
                System.out.println(guessesLeft + " guesses left.");
        }
                if(guess == number ){
                outcome = true;
                System.out.println("Correct! You win!");
                guessesLeft = 0;
        }
        }
    if (!outcome){
        System.out.println("The number was " + number);
        System.out.println("You lost.");
    
    }
    System.out.println("Try again (y/n)?");
    proceed = scanner.next();

    if (proceed.equals("n")){
        scanner.close();
        System.exit(0);
    }
    else if (proceed.equals("y")){
        guessesLeft = 10;
        number = randomNumber();
        System.out.println("Guess a number between 1 & 1000: ");
        guess = scanner.nextInt();

    }
    else {
        System.out.println("Bad Input :( ");
        scanner.close();
        System.exit(0);
    }
    }
    }

    public static int randomNumber() {
        return 1 + (int) (Math.random() * 1000);
    }
}
