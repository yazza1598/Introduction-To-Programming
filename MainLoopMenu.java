import java.util.ArrayList;
import java.util.Scanner;

public class MainLoopMenu
{

    private String _userName;
    private double _userMoney = 0;
    private String _existingMember;
    private int menuChoice = 0;
    private char cont;
    private SysUser _currentUser;
    private boolean keepRunning = true;
    Scanner myScanner = new Scanner(System.in);
    private ArrayList<SysUser> users = new ArrayList<SysUser>();

    public void UserExistence()
    {        
        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            _existingMember = myScanner.nextLine().toUpperCase();

            if (_existingMember.equals("N"))
            {
                createUser();
                MenuLoop();
            }
            else if (_existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                _userName = myScanner.nextLine();

                SysUser existingUser = findUserByName(_userName);
                if (existingUser != null)
                {
                    _currentUser = existingUser;
                    System.out.println("Welcome back " + _userName + "!");
                    MenuLoop();
                    keepRunning = false;
                }
                else
                {
                    System.out.println("User does not exist. ");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter 'Y' or 'N'.");
            }
        } while (keepRunning == true);

        System.out.println("Thank you for banking with us today. Goodbye! ");
        myScanner.close();
    }

    public void createUser()
    {
        boolean validName = false;
        while (!validName)
        {
            System.out.println("Enter your name here: ");
            _userName = myScanner.nextLine();
            if (_userName.isEmpty())
            {
                System.out.println("Name cannot be empty. Please enter a valid name.");
            }
            else
            {
                validName = true;
            }
        }

        System.out.println("How much do you have to start in your account? (£) ");
        _userMoney = myScanner.nextDouble();
        myScanner.nextLine();

        SysUser newUser = new SysUser(_userName, _userMoney);
        users.add(newUser);
        _currentUser = newUser;
        System.out.println("Welcome " + _userName + "! Your account has been created with £" + _userMoney + " in your account.");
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

    public boolean MenuLoop()
    {
        boolean inMenuLoop = true;
        boolean returnToStart = true;

        while(inMenuLoop == true)
        {
            System.out.println("Enter one of the menu options: Option 1: Deposit money to your account, Option 2: Withdraw money, Option 3: See balance, Option 4: Show all current users of the bank");
            menuChoice = myScanner.nextInt();
            myScanner.nextLine();

            if(menuChoice < 1 || menuChoice > 4)
            {
                System.out.println("Error, pick again. ");
            }
            else
            {
                System.out.println("You have chosen option " + menuChoice);

                switch(menuChoice)
                {
                    case 1:
                        Deposit();
                        break;
                    case 2:
                        Withdraw();
                        break;
                    case 3:
                        Balance();
                        break;
                    case 4:
                        ExistingUsers();
                        break;
                }

                System.out.println("Do you wish to continue? Y or N");
                cont = myScanner.nextLine().toUpperCase().charAt(0);

                if(cont == 'N')
                {
                    String quitChoice;

                    do
                    {
                        System.out.println("Do you want to go back to the start or quit? (S/Q)");
                        quitChoice = myScanner.nextLine().toUpperCase();

                        if(quitChoice.equals("S"))
                        {
                            inMenuLoop = false;
                        }
                        else if(quitChoice.equals("Q"))
                        {
                            inMenuLoop = false;
                            returnToStart = false;
                            keepRunning = false;
                        }
                        else
                        {
                            System.out.println("Enter a valid input");
                        }
                    }while(!(quitChoice.equals("S") || (quitChoice.equals("Q"))));
                }
            }
        }

        return returnToStart;
    }

    private void Deposit()
    {
        double depositAmount;
        System.out.println("How much money would you like to deposit? ");
        depositAmount = myScanner.nextDouble();
        myScanner.nextLine();
        
        if(depositAmount < 0)
        {
            System.out.println("Cannot deposit negative amount. Please try again.");
        }
        else
        {
            if(_currentUser.setMoney(_currentUser.getMoney() + depositAmount))
            {
                System.out.println("Your new balance is £" + _currentUser.getMoney());
            }
            else
            {
                System.out.println("Deposit failed. Please try again.");
            }   
        }
    }

    private void Withdraw()
    {
        double withdrawAmount;
        System.out.println("How much money would you like to withdraw? ");
        withdrawAmount = myScanner.nextDouble();
        myScanner.nextLine();

        if(withdrawAmount < 0)
        {
            System.out.println("Cannot withdraw negative amount. Please try again.");
        }
        else
        {
            if(_currentUser.setMoney(_currentUser.getMoney() - withdrawAmount))
            {
                System.out.println("Your new balance is £" + _currentUser.getMoney());
            }
            else
            {
                System.out.println("Withdrawal failed. Please try again.");
            }
        }
    }

    private void Balance()
    {
        System.out.println("Your name is " + _currentUser.getName() + ". You currently have £" + _currentUser.getMoney() + " in your account.");
    }

    private void ExistingUsers()
    {
        System.out.println("Here are the current users of the bank: ");
        for (SysUser user : users) {
            System.out.println("- " + user.getName());
        }
    }
}