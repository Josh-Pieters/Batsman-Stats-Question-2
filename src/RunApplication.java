import java.util.Scanner;
public class RunApplication
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("The cricketer name: ");
        String batsman = sc.nextLine();
        System.out.println("Enter the stadium: ");
        String stadium = sc.nextLine();
        System.out.println("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int totalRuns = sc.nextInt();

        CricketRunsScored cricket = new CricketRunsScored(batsman, stadium, totalRuns);
        cricket.printReport();
    }
}