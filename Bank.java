import java.util.ArrayList;

public class Bank
{
    private ArrayList<SysUser> _users = new ArrayList<SysUser>();
    private int _nextAccountNumber = 1;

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

    public Account OpenNewAccount(SysUser Owner, double InitialBalance)
    {
        if(Owner == null || InitialBalance < 0)
        {
            return null;
        }

        Account newAccount = new Account(_nextAccountNumber, Owner.getName(), InitialBalance);
        Owner.GetAllAccounts().add(newAccount);
        
        _nextAccountNumber = _nextAccountNumber + 1;
        return newAccount;
    }

    public ArrayList<SysUser> GetAllUsers()
    {
        return _users;
    }
}
