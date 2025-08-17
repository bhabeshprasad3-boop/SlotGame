import java.util.Scanner;
import java.util.Random;

public class slotgame {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();


        String playagain;
        int balance;
        int bet;

        System.out.println("🎰 Welcome to the Slot Machine Game!");
        System.out.println("💰 Enter your amount to play this game: " );
        balance = sc.nextInt();
        System.out.println("💰 Your starting balance is: ₹" + balance);
        System.out.println("\uD83C\uDFAF If you win, you get double your bet!");


        System.out.print("Press 'y' to start or 'n' to exit: ");

        playagain = sc.next().toLowerCase();

        while (playagain.equals("y")){
            String[] emoji = {"🍒", "🍊","🔔","💎"};


            System.out.println("Enter bet amount(minimum Rs10):  ");
            bet = sc.nextInt();

            if(bet<10){
                System.out.println("❌ Minimum bet is ₹10. Try again.");
                continue;
            }
            if(bet>balance){
                System.out.println("❌ You cannot bet more than your balance. Try again");
                continue;
            }

            System.out.print("🎲 Spinning");
            for(int i = 0 ; i<3 ; i++){
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();

            int randomemoji1 = rand.nextInt(emoji.length);
            Thread.sleep(400);
            int randomemoji2 = rand.nextInt(emoji.length);
            Thread.sleep(400);
            int randomemoji3 = rand.nextInt(emoji.length);
            Thread.sleep(400);


            System.out.println(emoji[randomemoji1]+" "+emoji[randomemoji2]+" "+emoji[randomemoji3]);

            if(randomemoji1 == randomemoji2 && randomemoji2 == randomemoji3){
                System.out.println("\uD83C\uDF89 JACKPOT! You won "+(bet * 2)+"Rs");
                balance = balance + bet;
                System.out.println("\uD83D\uDCB5Current Balance: "+balance+"Rs");
            }
            else {
                System.out.println("\uD83D\uDE1Elose.");
                balance = balance -bet;
                System.out.println("\uD83D\uDCB0Current Balance: "+balance+"Rs");
            }
            if(balance<10){
                System.out.println("\uD83D\uDEABInsufficient balance game over");
                break;
            }
            System.out.print("------------------------------\n");

            System.out.println("\uD83D\uDD01Do you want to play this game again(y/n): " );
            playagain = sc.next().toLowerCase();
        }


    }
}
