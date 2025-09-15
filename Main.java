// Matthew Stettnisch - Computer Science Major (Concentration in Software Development)
// First I import the scanner so I can get inputs from the user

import java.util.Scanner;
// Then (as always) we use this magic two lines of code that allows us to run the program
public class Main {
    public static void main(String[] args) {
        // I want to do a trivia quiz on what years certain Marvel (MCU) movies were released!
        Scanner sc = new Scanner(System.in);
        int userScore = 0;
        // I defined the scanner with the name "sc" 
        // Then I set the starting score for the user at 0
        // Add I did "userScore" since camelCase is conventional in Java programming
        System.out.println("Welcome to the MCU trivia game! Question #1: what year did Avengers Infinity War release?");
        int answer1 = sc.nextInt();
        if(answer1 == 2018){
            userScore++;
        }
        // Above, first I print out the question to the user so they could input the year they guess,
        // then I make there first answer an integer varbile, and the next line I'm saying "if the answer they gave
        // is 2019 then add one to the users score". ++ means add one, and also -- means minus one.
        // Now I just essentially do that same process two more times:
        System.out.println("Question #2: What year did Spiderman Homecoming release?");
        int answer2 = sc.nextInt();
        if(answer2 == 2017){
            userScore++;
        }
        System.out.println("Question #3: What year did Avengers Endgame release?");
        int answer3 = sc.nextInt();
        if(answer3 == 2019){
            userScore++;
        }
        // Now, the userScore variable has the final score stored, so printing it here gives the users score for the game 
        // (and you don't put quotation marks to print variables, as we went over on week one).
        System.out.println("You're finished! Your final score is: " + userScore + " out of 3!"); 
        System.out.println("If you're curious what you may have gotten wrong, the correct answers in order were: 2018, 2017, 2019.");

    }
}