import java.util.ArrayList;
import java.util.Scanner;

public class MainLoopMenu
{
    private String _userName;
    private double _userMoney = 0;
    private String _existingMember;
    private int menuChoice = 0;
    private String cont;
    private SysUser _currentUser;
    private Account _currentAccount;
    

    private Scanner myScanner = new Scanner(System.in);
    private Bank bank = new Bank();

    public void UserExistence()
    {
        boolean keepRunning = true;
        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            _existingMember = myScanner.nextLine().toUpperCase();

            if (_existingMember.equals("N"))
            {
                CreateUser();
                keepRunning = MenuLoop();
            }
            else if (_existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                _userName = myScanner.nextLine();

                SysUser existingUser = bank.FindUserByName(_userName);
                if (existingUser != null)
                {
                    _currentUser = existingUser;
                    _currentAccount = _currentUser.GetAccount(0);
                    System.out.println("Welcome back " + _userName + "!");
                    keepRunning = MenuLoop();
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

    public void CreateUser()
    {
        SysUser newUser = null;
        while (newUser == null)
        {
            System.out.println("Enter your name here: ");
            _userName = myScanner.nextLine();

            newUser = bank.AddNewUser(_userName);
            if (newUser == null)
            {
                System.out.println("Invalid name or user already exists. Please try again.");
            }
        }

        Account newAccount = null;
        while (newAccount == null)
        {
            System.out.println("What type of account would you like to open? (1:Savings, 2:Current, 3:Credit)");
            int AccountType = myScanner.nextInt();
            myScanner.nextLine();

            System.out.println("How much do you have to start in your account? (£) ");
            _userMoney = myScanner.nextDouble();
            myScanner.nextLine();

            newAccount = bank.OpenNewAccount(newUser, AccountType, _userMoney);
            if (newAccount == null)
            {
                System.out.println("Invalid initial balance. Please try again.");
            }
        }

        _currentUser = newUser;
        _currentAccount = newAccount;
        System.out.println("Welcome " + _userName + "! Your " + newAccount.getAccountType() + " account has been created with £" + _userMoney + " in your account.");
    }

    public boolean MenuLoop()
    {
        boolean inMenuLoop = true;
        boolean returnToStart = true;

        while(inMenuLoop == true)
        {
            System.out.println("Enter one of the menu options: ");
            System.out.println("1: Deposit");
            System.out.println("2: Withdraw");
            System.out.println("3: Balance");
            System.out.println("4: Existing Users");
            System.out.println("5: Open New Account");
            System.out.println("6: Choose Account");
            menuChoice = myScanner.nextInt();
            myScanner.nextLine();

            if(menuChoice < 1 || menuChoice > 6)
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
                    case 5:
                        OpenNewAccount();
                        break;
                    case 6:
                        ChooseAccount();
                        break;
                }

                System.out.println("Do you wish to continue? Y or N");
                cont = myScanner.nextLine().toUpperCase();
                if(cont.equals("N"))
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
                        }
                        else
                        {
                            System.out.println("Enter a valid input");
                        }
                    }while(!(quitChoice.equals("S") || (quitChoice.equals("Q"))));
                }
                else if(!(cont.equals("Y")) && !(cont.equals("N")))
                {
                    System.out.println("Invalid input. Going back to the choice selection.");
                }
            }
        }

        return returnToStart;
    }

    private Account GetCurrentUserAccount()
    {
        return _currentAccount;
    }

    private void Deposit()
    {
        double depositAmount;

        System.out.println("How much money would you like to deposit? ");
        depositAmount = myScanner.nextDouble();
        myScanner.nextLine();

        Account currentAccount = GetCurrentUserAccount();
        
        if(depositAmount <= 0)
        {
            System.out.println("Cannot deposit chosen amount. Please try again.");
        }
        else
        {
            if(currentAccount.Deposit(depositAmount))
            {
                System.out.println("Your new balance is £" + currentAccount.getBalance());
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

        Account currentAccount = GetCurrentUserAccount();

        if(withdrawAmount <= 0)
        {
            System.out.println("Cannot withdraw chosen amount. Please try again.");
        }
        else
        {
            if(currentAccount.Withdraw(withdrawAmount))
            {
                System.out.println("Your new balance is £" + currentAccount.getBalance());
            }
            else
            {
                System.out.println("Withdrawal failed. Please try again.");
            }
        }
    }

    private void Balance()
    {
        Account currentAccount = GetCurrentUserAccount();
        System.out.println("Your current balance is £" + currentAccount.getBalance() + " and your maximum spending limit is £" + currentAccount.getAvailableBalance());
    }

    private void ExistingUsers()
    {
        System.out.println("Here are the current users of the bank: ");
        ArrayList<SysUser> allUsers = bank.GetAllUsers();
        for(SysUser user : allUsers)
        {
            System.out.println(user.getName());
        }
    }

    private String getAccountTypeName(int Choice)
    {
        switch(Choice)
        {
            case 1:
                return "Savings";
            case 2:
                return "Current";
            case 3:
                return "Credit";
            default:
                return null;
        }
    }

    private void OpenNewAccount()
    {
        Account newAccount = null;
        boolean cancelled = false;

        while (newAccount == null && !cancelled)
        {
            System.out.println("What type of account would you like to open? (1:Savings, 2:Current, 3:Credit)");
            int AccountType = myScanner.nextInt();
            myScanner.nextLine();

            if(AccountType == 0)
            {
                cancelled = true;
            }
            else
            {
                System.out.println("How much do you have to start in your account? (£) ");
                _userMoney = myScanner.nextDouble();
                myScanner.nextLine();

                newAccount = bank.OpenNewAccount(_currentUser, AccountType, _userMoney);
                if (newAccount == null)
                {
                    System.out.println("Invalid initial balance. Please try again.");
                }
            }
        }

        if(newAccount != null)
        {
            _currentAccount = newAccount;
            System.out.println("Your " + newAccount.getAccountType() + " account has been created with £" + _userMoney + " in your account.");
        }
    }

    private void ChooseAccount()
    {
        ArrayList<Account> userAccounts = _currentUser.GetAllAccounts();

        System.out.println("Your accounts: ");

        for (int i = 0; i < userAccounts.size(); i++)
        {
            Account account = userAccounts.get(i);
            System.out.println((i + 1) + ": " + account.getAccountType() + " (Balance: £" + account.getBalance() + ")");
        }

        int choice = 0;
        while (choice < 1 || choice > userAccounts.size())
        {
            System.out.println("Enter the number of the account you want to select: ");
            choice = myScanner.nextInt();
            myScanner.nextLine();

            if (choice < 1 || choice > userAccounts.size())
            {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        _currentAccount = userAccounts.get(choice - 1);
        System.out.println("You have selected your " + _currentAccount.getAccountType() + " account.");
    }
}