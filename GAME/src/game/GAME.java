
package game;
import java.util.*; //importation of all packages

public class GAME {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       //Created a scanner object to read the users input
        TreeSet<Integer> correctSolution = new TreeSet<>(); //TreeSet is created to store the correct solution
        
        System.out.println("Welcome to Edureka's Math Trivia Game "+"\u2665");    //Welcome message
        
        while (true) {      //condition to be met
            int num1 = createRandomNumber();    //First number to be random
            int num2 = createRandomNumber();    //Second number to be random
            char operator = createRandomOperator(); //Operator to be random
            
            int result = calculateSolution(num1, num2, operator);   //calculates the random 2 numbers along with the random operator
            
            System.out.println("What is : " + num1 + " " + operator + " " + num2 + " = ?"); //Math problem
            System.out.print("Enter your solution (or enter 999 to quit): ");
            
            int userSolution = scanner.nextInt();
            
            if (userSolution == 999) {      //Allows for the user to quit the program
                System.out.println("Thank you for playing "+"\uD83D\uDE00");
                break;
            }
            
            if (userSolution == result) {   //check if the users answer is correct
                System.out.println("Good job, that is correct"+"\u2B50"); //Will print correct with a star if the users solution = the correct solution
                correctSolution.add(userSolution);
            } else {        //checks if users answer is incorrect 
                System.out.println("Incorrect. The correct answer is: " + result+" "+"\uD83D\uDE48"); //Prints the right answer if solution input by the user is wrong with a monkey covering its eyes emoji
            }
        }
        
        System.out.println("Correct solutions saved in TreeSet: " + correctSolution); 
    }
    
    public static int createRandomNumber() {
        return (int) (Math.random() * 10) + 1;  //Allows for generation of random numbers from 1-10
    }
    
    public static char createRandomOperator() {
        char[] operators = {'+', '-', '*', '/'};    //Created a character array for the operators
        int randomIndex = (int) (Math.random() * operators.length); //allows for the operators to be at random
        return operators[randomIndex];    
    }
    
    public static int calculateSolution(int num1, int num2, char operator) {
        int result = 0;
        //Randomization of operators
        switch (operator) {
            case '+':
                result = num1 + num2;   // Allows for the 2 random numbers to be added if the + operator is randomly picked 
                break;
            case '-':
                result = num1 - num2;  //Allows for the 2 random numbers to be subtracted if the - operator is randomly picked 
                break;
            case '*':
                result = num1 * num2;    //Allows for the 2 random numbers to be multiplied if the * operator is randomly picked
                break;
            case '/':
                result = num1 / num2;    //Allows for the 2 random numbers to be divided if the / operator is randomly picked
                break;
        }
        return result;
    }
}


