import java.util.Random;
import java.util.Scanner;
public class RockPaperSisccer
{
    public static void main(String[] args) 
    {
        
        Scanner scan=new Scanner(System.in);
        while (true)
        { 
           
            String[] rps={"r","p","s"};
            String compMove=rps[new Random().nextInt(rps.length)];
            String playerMove;
            
            while (true)
            { 
                System.out.println("Enter your move(r,p,or s):");
                playerMove=scan.nextLine();
                if (playerMove.equals("r") || playerMove.equals("p") || playerMove.equals("s"))
                {
                    break;
                }
                System.out.println(playerMove+"is not Valid move");       
            }
            System.out.println("computerMove:"+" "+compMove);
            if(playerMove.equals(compMove))
            {
                System.out.println("The game tie!");
            }
            else if(playerMove.equals("r"))
            {
                if(compMove.equals("p"))
                {
                    System.out.println("you lose!");
                }
                else if(compMove.equals("s"))
                {
                    System.out.println("You win!");
                }
            }
            else if(playerMove.equals("p"))
            {
                if(compMove.equals("s"))
                {
                    System.out.println("you lose!");
                }
                else if(compMove.equals("r"))
                {
                    System.out.println("You win!");
                }
            }
            else if(playerMove.equals("s"))
            {
                if(compMove.equals("r"))
                {
                    System.out.println("you lose!");
                }
                else if(compMove.equals("p"))
                {
                    System.out.println("You win!");
                }
            }
            System.out.println("payAgin(Yes/No)");
            String playAgain=scan.nextLine();
            if(! playAgain.equals("yes"))
            {
                break;
            }
           
            
        }
        scan.close();

        
        
    }
}
