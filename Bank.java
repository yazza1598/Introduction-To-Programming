import java.util.ArrayList;

public class Bank
{
    private ArrayList<SysUser> _users = new ArrayList<SysUser>();
    private int _accountNumber = 1;
    private static final double _savingsInterestRate = 0.025;
    private static final double _creditLimit = 500.0;

    // Method to add a new user to the bank
    public SysUser AddNewUser(String Name)
    {
        // Check if the provided name is valid and not already taken
        if(Name == null || Name.trim().isEmpty())
        {
            return null;
        }
        
        // Check if a user with the same name already exists
        if(FindUserByName(Name) != null)
        {
            return null;
        }

        // Create a new SysUser object and add it to the list of users
        SysUser newUser = new SysUser(Name);
        _users.add(newUser);
        return newUser;
    }

    // Method to find a user by their name
    public SysUser FindUserByName(String Name)
    {
        // Check if the provided name is valid
        if(Name == null)
        {
            return null;
        }

        // Iterate through the list of users and return the user with the matching name, matching case doesn't matter
        for(SysUser user : _users)
        {
            if(user.getName().equalsIgnoreCase(Name))
            {
                return user;
            }
        }
        return null;
    }

    // Method to open a new account for a user
    public Account OpenNewAccount(SysUser Owner, int AccountType, double InitialBalance)
    {
        if(Owner == null || InitialBalance < 0)
        {
            return null;
        }

        // Create a new account based on the specified account type
        Account newAccount;
        switch(AccountType)
        {
            case 1: 
            // Savings account
                newAccount = new SavingsAccount(_accountNumber, Owner.getName(), InitialBalance, _savingsInterestRate);
                break;
            case 2:
            // Current account
                newAccount = new CurrentAccount(_accountNumber, Owner.getName(), InitialBalance);
                break;
            case 3:
            // Credit account
                newAccount = new CreditAccount(_accountNumber, Owner.getName(), InitialBalance, _creditLimit);
                break;
            default:
                return null;
        }
        
        // Add the new account to the user's list of accounts
        Owner.AddAccount(newAccount);
        
        _accountNumber = _accountNumber + 1;
        return newAccount;
    }

    // Getter method for the list of all users in the bank
    public ArrayList<SysUser> GetAllUsers()
    {
        return _users;
    }
}
