import java.util.ArrayList;
import java.util.Scanner;

public class MainLoopMenu
{
    // All the variables used in the program
    private String _userName;
    private double _userMoney = 0;
    private String _existingMember;
    private int menuChoice = 0;
    private String cont;
    private SysUser _currentUser;
    private Account _currentAccount;
    

    private Scanner myScanner = new Scanner(System.in);
    private Bank bank = new Bank();

    // Method to check if the user is an existing member or not
    public void UserExistence()
    {
        boolean keepRunning = true;
        do
        {
            System.out.println("Welcome to the Bank of Adam. Are you an existing member? (Y/N)");
            _existingMember = myScanner.nextLine().toUpperCase();

            if (_existingMember.equals("N"))
            {
                // Goes to the CreateUser method to create a new user and account
                CreateUser();
                // Goes to the MenuLoop method to display the menu options
                keepRunning = MenuLoop();
            }
            else if (_existingMember.equals("Y"))
            {
                System.out.println("Enter your full name (First Name and Surname): ");
                _userName = myScanner.nextLine();

                SysUser existingUser = bank.FindUserByName(_userName);
                if (existingUser != null)
                {
                    // If the user exists, set the current user and account, and go to the MenuLoop method
                    _currentUser = existingUser;
                    _currentAccount = _currentUser.GetAccount(0);
                    System.out.println("Welcome back " + _userName + "!");
                    keepRunning = MenuLoop();
                }
                else
                {
                    // If the user does not exist, display an error message and go back to the start of the loop
                    System.out.println("User does not exist. ");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter 'Y' or 'N'.");
            }
        } while (keepRunning == true);

        // Close the scanner and exit the program
        System.out.println("Thank you for banking with us today. Goodbye! ");
        myScanner.close();

    }

    // Method to create a new user and account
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
            System.out.println("1: Savings Account - keep money safe, no overdraft but you will earn interest on balance. ");
            System.out.println("2: Current Account - everyday use, £500 overdraft available so you can go to -£500 in your account. ");
            System.out.println("3: Credit Account - up to £500 limit. A negative balance is what you owe and deposits will reduce the amount you owe.");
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

        // Set the current user and account, and display a welcome message
        _currentUser = newUser;
        _currentAccount = newAccount;
        System.out.println("Welcome " + _userName + "! Your " + newAccount.getAccountType() + " account has been created with £" + _userMoney + " in your account.");
    }

    // Method to display the menu options and handle user input
    public boolean MenuLoop()
    {
        // Variable to control the menu loop and whether to return to the start or exit the program
        boolean inMenuLoop = true;
        boolean returnToStart = true;

        while(inMenuLoop == true)
        {
            // Display the menu options and get user input
            System.out.println("Enter one of the menu options: ");
            System.out.println("1: Deposit");
            System.out.println("2: Withdraw");
            System.out.println("3: Balance");
            System.out.println("4: Existing Users");
            System.out.println("5: Open New Account");
            System.out.println("6: Choose Account");
            menuChoice = myScanner.nextInt();
            myScanner.nextLine();

            // Check if the user input is valid and handle the corresponding action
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

                // Ask the user if they want to continue or exit the menu loop
                System.out.println("Do you wish to continue? Y or N");
                cont = myScanner.nextLine().toUpperCase();
                if(cont.equals("N"))
                {
                    // If the user chooses to exit, ask if they want to go back to the start or quit the program
                    String quitChoice;

                    do
                    {
                        System.out.println("Do you want to go back to the start or quit? (S/Q)");
                        quitChoice = myScanner.nextLine().toUpperCase();

                        if(quitChoice.equals("S"))
                        {
                            // If the user chooses to go back to the start, exit the menu loop and return to the start of the program
                            inMenuLoop = false;
                        }
                        else if(quitChoice.equals("Q"))
                        {
                            // If the user chooses to quit, exit the menu loop and the program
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

    // Method to get the current user's account
    private Account GetCurrentUserAccount()
    {
        return _currentAccount;
    }

    // Method to deposit money into the current user's account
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
            // Attempt to deposit the amount into the current account and display the new balance or an error message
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

    // Method to withdraw money from the current user's account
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
            // Attempt to withdraw the amount from the current account and display the new balance or an error message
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

    // Method to display the current user's account balance and available spending limit
    private void Balance()
    {
        Account currentAccount = GetCurrentUserAccount();
        System.out.println("Your current balance is £" + currentAccount.getBalance() + " and your maximum spending limit is £" + currentAccount.getAvailableBalance());
    }

    // Method to display all existing users of the bank
    private void ExistingUsers()
    {
        System.out.println("Here are the current users of the bank: ");
        ArrayList<SysUser> allUsers = bank.GetAllUsers();
        for(SysUser user : allUsers)
        {
            System.out.println(user.getName());
        }
    }

    // Method to open a new account for the current user
    private void OpenNewAccount()
    {
        // Variable to hold the new account and a flag to indicate if the user cancelled the operation
        Account newAccount = null;
        boolean cancelled = false;

        while (newAccount == null && !cancelled)
        {
            System.out.println("What type of account would you like to open? (1:Savings, 2:Current, 3:Credit), press 0 to cancel");
            System.out.println("1: Savings Account - keep money safe, no overdraft but you will earn interest on balance. ");
            System.out.println("2: Current Account - everyday use, £500 overdraft available so you can go to -£500 in your account. ");
            System.out.println("3: Credit Account - up to £500 limit. A negative balance is what you owe and deposits will reduce the amount you owe.");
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

                // Attempt to open a new account for the current user and display a success or error message
                newAccount = bank.OpenNewAccount(_currentUser, AccountType, _userMoney);
                if (newAccount == null)
                {
                    System.out.println("Invalid initial balance. Please try again.");
                }
            }
        }

        // If the new account was successfully created, set it as the current account and display a success message
        if(newAccount != null)
        {
            _currentAccount = newAccount;
            System.out.println("Your " + newAccount.getAccountType() + " account has been created with £" + _userMoney + " in your account.");
        }
    }

    // Method to allow the user to choose which account they want to use if they have multiple accounts
    private void ChooseAccount()
    {
        // Get the list of accounts for the current user and display them
        ArrayList<Account> userAccounts = _currentUser.GetAllAccounts();

        System.out.println("Your accounts: ");

        // Loop through the user's accounts and display them with their account type and balance
        for (int i = 0; i < userAccounts.size(); i++)
        {
            Account account = userAccounts.get(i);
            System.out.println((i + 1) + ": " + account.getAccountType() + " (Balance: £" + account.getBalance() + ")");
        }

        // Prompt the user to select an account by entering the corresponding number, and validate their input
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

        // Set the selected account as the current account and display a confirmation message
        _currentAccount = userAccounts.get(choice - 1);
        System.out.println("You have selected your " + _currentAccount.getAccountType() + " account.");
    }
}