import java.util.Scanner;

public class MainLoopMenu
{
    private int menuChoice = 0;
    private String cont = "";

    public void UserExistence()
    {

        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            sysUser._existingMember = myScanner.nextLine().toUpperCase();

            if(sysUser._existingMember.equals("N"))
            {
                sysUser.createUser();
                sysUser newUser = new sysUser(sysUser.getName(), sysUser.getMoney());
                _userArray.add(newUser);
                MenuLoop();
            }
            else if(sysUser._existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                sysUser.getName = myScanner.nextLine();

                if(sysUser._userArray.contains(sysUser.getName()))
                {
                    System.out.println("Welcome back " + sysUser.getName() + "!");
                    MenuLoop();
                }
                else
                {
                    System.out.println("User does not exist. ");
                    sysUser._existingMember = "";
                    MainMenu();
                }
            }
            else
            {
                System.out.println("Select an appropriate answer. ");
            }
        }while (!(sysUser._existingMember.equals("N") || sysUser._existingMember.equals("Y")));
    }

    public static void MenuLoop()
    {
        System.out.println("Welcome to the Bank of Adam, " + sysUser.getName());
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
        sysUser.setMoney = sysUser.getMoney + depositAmount;

        System.out.println("Your new balance is £" + sysUser.getMoney);
    }

    private static void Method2()
    {
        int withdrawAmount;
        System.out.println("You have chose option " + menuChoice);
        System.out.println("How much money would you like to withdraw? ");
        withdrawAmount = myScanner.nextInt();
        myScanner.nextLine();

        while(sysUser.getMoney < withdrawAmount)
        {
            System.out.println("You do not have enough money to withdraw that amount. Please try again. ");
            System.out.println("How much money would you like to withdraw? ");
            withdrawAmount = myScanner.nextInt();
            myScanner.nextLine();
        }
        sysUser.setMoney = sysUser.getMoney - withdrawAmount;
        System.out.println("Your new balance is £" + sysUser.getMoney);
    }

    private static void Method3()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("Your name is " + sysUser.userName + ". You currently have £" + sysUser.getMoney + " in your account.");
    }

    private static void Method4()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("All the users of the bank are " + sysUser.userArray);
    }
}