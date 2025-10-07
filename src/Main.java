import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playerA = "";
        String playerB = "";
        String finished = "Y";
        boolean done = false;
        do {
            do {
                System.out.println("Enter move for player A");
                playerA = in.nextLine();
                //check for three conditions (r,p, or s
                if (playerA.equalsIgnoreCase("R") || playerA.equalsIgnoreCase("P") || playerA.equalsIgnoreCase("S")) {
                    done = true;
                }
            } while (!done);
            done = false;
            //validate input for player B

            do {
                System.out.println("Enter move for player B");
                playerB = in.nextLine();
                //check for three conditions (r,p, or s
                if (playerB.equalsIgnoreCase("R") || playerB.equalsIgnoreCase("P") || playerB.equalsIgnoreCase("S")) {
                    done = true;
                }
            } while (!done);

            if (playerA.equalsIgnoreCase("R")) {
                if (playerB.equalsIgnoreCase("R")) {
                    System.out.println("It's a tie");
                } else if (playerB.equalsIgnoreCase("S")) {
                    System.out.println("Rock breaks Scissor, Player A wins!");
                } else {
                    System.out.println("Paper covers Rock, Player B wins!");
                }

            } else if (playerA.equalsIgnoreCase("P")) {
                if (playerB.equalsIgnoreCase("R")) {
                    System.out.println("Paper covers Rock, Player A wins!");
                } else if (playerB.equalsIgnoreCase("S")) {
                    System.out.println("Scissors cut Paper, player B wins!");
                } else {
                    System.out.println("It's a tie");
                }

            } else if (playerB.equalsIgnoreCase("R")) {
                System.out.println("Rock breaks Scissors, Player B wins!");
            } else if (playerB.equalsIgnoreCase("S")) {
                System.out.println("It's a tie");
            } else {
                System.out.println("Scissors cut Paper, Player A wins!");
            }
            while (!done) ;

            do {
                System.out.println("Would you like to play again?[Y/N]");
                finished = in.nextLine();
                if (finished.equalsIgnoreCase("Y")) {
                    done=true;
                } else if (finished.equalsIgnoreCase("N")) {
                    System.out.println("Goodbye");
                    done=true;
                } else {
                    System.out.println("Please enter Y or N");
                done=false;}
            }while (!done);
        } while (finished.equalsIgnoreCase("Y"));
    }
}