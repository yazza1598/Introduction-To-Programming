import java.util.ArrayList;
import java.util.Scanner;

public class MainLoopMenu
{
    private String _userName;
    private double _userMoney;
    private String _existingMember;
    private int menuChoice = 0;
    private String cont = "";
    private SysUser _currentUser;

    Scanner myScanner = new Scanner(System.in);
    private ArrayList<SysUser> users = new ArrayList<SysUser>();

    public SysUser createUser()
    {
        System.out.println("Enter your full name (First Name and Surname): ");
        _userName = myScanner.nextLine();
        System.out.println("How much do you have to start in your account? (£) ");
        _userMoney = myScanner.nextDouble();
        myScanner.nextLine();

        SysUser newUser = new SysUser(_userName, _userMoney);
        users.add(newUser);
        _currentUser = newUser;

        return newUser;
    }

    private SysUser findUserByName(String name)
    {
        for (SysUser user : users)
        {
            if (user.getName().equalsIgnoreCase(name))
            {
                return user;
            }
        }
        return null;
    }

    public void UserExistence()
    {
        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            _existingMember = myScanner.nextLine().toUpperCase();

            if(_existingMember.equals("N"))
            {
                createUser();
                MenuLoop();
            }
            else if(_existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                _userName = myScanner.nextLine();

                SysUser existingUser = findUserByName(_userName);
                if (existingUser != null)
                {
                    _currentUser = existingUser;
                    System.out.println("Welcome back " + _userName + "!");
                    MenuLoop();
                }
                else
                {
                    System.out.println("User does not exist. ");
                    _existingMember = "";
                }
            }
            else
            {
                System.out.println("Select an appropriate answer. ");
            }
        }while (!(_existingMember.equals("N") || _existingMember.equals("Y")));
    }

    public void MenuLoop()
    {
        System.out.println("Welcome to the Bank of Adam, " + _currentUser.getName());
        menuChoice = 0;
        while(menuChoice < 1 || menuChoice > 4)
        {
            System.out.println("Enter one of the menu options: Option 1: Deposit money to your account, Option 2: Withdraw money, Option 3: See balance, Option 4: Show all current users of the bank");
            menuChoice = myScanner.nextInt();
            myScanner.nextLine();
            if(menuChoice == 1)
            {
                Deposit();
            }
            else if(menuChoice == 2)
            {
                Withdraw();
            }
            else if(menuChoice == 3)
            {
                Balance();
            }
            else if(menuChoice == 4)
            {
                ExistingUsers();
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
                                menuChoice = 0;
                                UserExistence();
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

    private void Deposit()
    {
        double depositAmount;
        System.out.println("You have chose option " + menuChoice);
        System.out.println("How much money would you like to deposit? ");
        depositAmount = myScanner.nextDouble();
        myScanner.nextLine();
        _currentUser.setMoney(_currentUser.getMoney() + depositAmount);
        System.out.println("Your new balance is £" + _currentUser.getMoney());
    }

    private void Withdraw()
    {
        double withdrawAmount;
        System.out.println("You have chose option " + menuChoice);
        System.out.println("How much money would you like to withdraw? ");
        withdrawAmount = myScanner.nextDouble();
        myScanner.nextLine();

        while(_currentUser.getMoney() < withdrawAmount)
        {
            System.out.println("You do not have enough money to withdraw that amount. Please try again. ");
            System.out.println("How much money would you like to withdraw? ");
            withdrawAmount = myScanner.nextDouble();
            myScanner.nextLine();
        }
        _currentUser.setMoney(_currentUser.getMoney() - withdrawAmount);
        System.out.println("Your new balance is £" + _currentUser.getMoney());
    }

    private void Balance()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("Your name is " + _currentUser.getName() + ". You currently have £" + _currentUser.getMoney() + " in your account.");
    }

    private void ExistingUsers()
    {
        System.out.println("You have chose option " + menuChoice);
        System.out.println("Here are the current users of the bank: ");
        for (SysUser user : users) {
            System.out.println("- " + user.getName());
        }
    }
}