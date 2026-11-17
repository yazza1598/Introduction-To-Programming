import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class DigitalArtefact 
{
    public static Scanner myScanner = new Scanner(System.in);
    public static ArrayList<sysUser> userArray = new ArrayList<sysUser>();
    private static String existingMember;
    private static String userName;
    private static int userMoney;
    private static int menuChoice = 0;
    private static String cont = "";
    public static void main(String[] args)
    {
        MainMenu();
    }
    public static void MainMenu()
    {
        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            existingMember = myScanner.nextLine().toUpperCase();
            
            if(existingMember.equals("N"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                userName = myScanner.nextLine();
                System.out.println("How much do you have to start in your account? (£) ");
                userMoney = myScanner.nextInt();
                myScanner.nextLine();

                sysUser s1 = new sysUser(userName, userMoney);
                userArray.add(s1);

                MenuLoop();
            }
            else if(existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                userName = myScanner.nextLine();
                if(userArray.contains(userName))
                {
                    System.out.println("Welcome back " + userName + "!");
                    MenuLoop();
                }
                else
                {
                    System.out.println("User does not exist. ");
                    existingMember = "";
                    MainMenu();
                }
            }
            else
            {
                System.out.println("Select an appropriate answer. ");
            }
        } while (!(existingMember.equals("N") || existingMember.equals("Y")));
    }

    public static void MenuLoop()
    {
        menuChoice = 0;
        System.out.println("Welcome to the Bank of Adam, " + userName);
        while(menuChoice < 1 || menuChoice > 4)
        {
            System.out.println("Enter one of the menu options: Option 1: Deposit money to your account, Option 2: Withdraw money, Option 3: See balance, Option 4: Show all current users of the bank");
            menuChoice = myScanner.nextInt();
            myScanner.nextLine();
            if(menuChoice == 1)
            {
                Method1();
            }
            else if(menuChoice == 2)
            {
                Method2();
            }
            else if(menuChoice == 3)
            {
                Method3();
            }
            else if(menuChoice == 4)
            {
                Method4();
            }
            if(menuChoice >= 1 && menuChoice <= 4)
            {
                do
                {
                    System.out.println("Do you wish to continue? Y or N");
                    cont = myScanner.nextLine().toUpperCase();
                }while(!(cont.equals("Y") || cont.equals("N")));
                
                if(cont.equals("Y"))
                    {
                        menuChoice = 0;
                    }
                    else if(cont.equals("N"))
                    {
                        System.out.println("Do you want to go back to the start or quit? (S/Q)");
                        String quitStr = myScanner.nextLine().toUpperCase();
                        do{
                            if(quitStr.equals("S"))
                            {
                                MainMenu();
                            }
                            else if(quitStr.equals("Q"))
                            {
                                System.out.println("Thank you for banking with us today. Goodbye. ");
                            }
                        }while(!(quitStr.equals("S")||quitStr.equals("Q")));

                    }
            }
            else
            {
                System.out.println("Error, pick again. ");
            }

        }

        myScanner.close();
    }

    private static void Method1()
    {
        int depositAmount = 0;
        System.out.println("You have chose option " + menuChoice);
        System.out.println("How much money would you like to deposit? ");
        depositAmount = myScanner.nextInt();
        myScanner.nextLine();
        userMoney = userMoney + depositAmount;

        System.out.println("Your new balance is £" + userMoney);
    }

    private static void Method2()
    {
        int withdrawAmount;
        System.out.println("You have chose option " + menuChoice);
        System.out.println("How much money would you like to withdraw? ");
        withdrawAmount = myScanner.nextInt();
        myScanner.nextLine();

        while(userMoney < withdrawAmount)
        {
            System.out.println("You do not have enough money to withdraw that amount. Please try again. ");
            System.out.println("How much money would you like to withdraw? ");
            withdrawAmount = myScanner.nextInt();
            myScanner.nextLine();
        }
        userMoney = userMoney - withdrawAmount;
        System.out.println("Your new balance is £" + userMoney);
    }

    private static void Method3()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("Your name is " + userName + ". You currently have £" + userMoney + " in your account.");
    }

    private static void Method4()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("All the users of the bank are " + userArray);
    }
}