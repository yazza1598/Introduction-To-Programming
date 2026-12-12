import java.util.ArrayList;

public class Bank
{
    private ArrayList<SysUser> _users = new ArrayList<SysUser>();
    private int _accountNumber = 1;
    private static final double _savingsInterestRate = 0.025;
    private static final double _creditLimit = 500.0;

    public SysUser AddNewUser(String Name)
    {
        if(Name == null || Name.trim().isEmpty())
        {
            return null;
        }
        
        if(FindUserByName(Name) != null)
        {
            return null;
        }

        SysUser newUser = new SysUser(Name);
        _users.add(newUser);
        return newUser;
    }

    public SysUser FindUserByName(String Name)
    {
        if(Name == null)
        {
            return null;
        }

        for(SysUser user : _users)
        {
            if(user.getName().equalsIgnoreCase(Name))
            {
                return user;
            }
        }
        return null;
    }

    public Account OpenNewAccount(SysUser Owner, int AccountType, double InitialBalance)
    {
        if(Owner == null || InitialBalance < 0)
        {
            return null;
        }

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
        
        Owner.AddAccount(newAccount);
        
        _accountNumber = _accountNumber + 1;
        return newAccount;
    }

    public ArrayList<SysUser> GetAllUsers()
    {
        return _users;
    }
}
