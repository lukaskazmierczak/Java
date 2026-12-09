public class RockPaperScissors {
    public static void main(String[] args) {
        int player1Wins = 0;
        int player2Wins = 0;
        for(int i = 0; i < 5; i++){
            int score = runGame();
            if (score == 1){
                player1Wins++;
            }
            else if (score == 2){
                player2Wins++;
            }
        }
        while (player1Wins == player2Wins){
            System.out.println("Tiebreaker!");
            int winner = runGame();
            if (winner == 1){
                player1Wins++;
            }
            else if (winner == 2){
                player2Wins++;
            }
        }
        printSeriesResults(player1Wins, player2Wins);
    }

    public static String getChoice() {
        String[] choices = { "Rock", "Paper", "Scissors" };
        int randomNumber = (int) (Math.random() * 3);
        return choices[randomNumber];
    }

    public static int getWinner(String player1, String player2) {
        if (player1 == player2) {
            return 0;
        } else if (
            player1 == "Rock"     && player2 == "Scissors" ||
            player1 == "Paper"    && player2 == "Rock"     ||
            player1 == "Scissors" && player2 == "Paper"    
        ) {
            return 1;
        } else {
            return 2;
        }
    }

    public static void printResults(int winner) {
        if (winner == 0) {
            System.out.println("It's a tie!");
        } else if (winner == 1) {
            System.out.println("Player 1 wins!");
        } else {
            System.out.println("Player 2 wins!");
        }
    }
    public static int runGame(){
        printBanner();
        
        String player1 = getChoice();
        String player2 = getChoice();

        System.out.println("Player 1 choice: " + player1);
        System.out.println("Player 2 choice: " + player2);

        int winner = getWinner(player1, player2);

        printResults(winner);
        
        printBanner();
        
        return winner;
    }
    public static void printSeriesResults(int player1Wins, int player2Wins){
        System.out.println("\n***Series Results***\n");
        System.out.println("Player 1 score: " + player1Wins);
        System.out.println("Player 2 score: " + player2Wins);
            
        if (player1Wins > player2Wins){
            System.out.println("Player 1 Wins!");
        }
        else if (player1Wins < player2Wins){
            System.out.println("Player 2 Wins!");
        }
        else{
            System.out.println("The series is tied!");
        }
    }
    public static void printBanner(){
        System.out.println("\n******************************\n");
    }
}
