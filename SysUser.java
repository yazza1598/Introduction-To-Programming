import java.util.ArrayList; 

public class SysUser
{
    private String _userName;
    private ArrayList<Account> _accounts = new ArrayList<Account>();

    public SysUser(String Name)
    {
        this._userName = Name;
    }
    
    // Default constructor for SysUser class
    public SysUser()
    {    
    }

    // Setter method for the user's name
    public void setName(String Name)
    {
        this._userName = Name;
    }

    // Getter method for the user's name
    public String getName()
    {
        return this._userName;
    }

    // Getter method for the user's accounts
    public Account GetAccount(int index)
    {
        if(index < 0 || index >= _accounts.size())
        {
            return null;
        }

        return this._accounts.get(index);
    }

    // Getter method for the number of accounts the user has
    public int GetAccountCount()
    {
        return this._accounts.size();
    }

    // Getter method for the list of all accounts the user has
    public ArrayList<Account> GetAllAccounts()
    {
        return this._accounts;
    }

    // Method to add a new account to the user's list of accounts
    public boolean AddAccount(Account newAccount)
    {
        if(newAccount == null)
        {
            return false;
        }

        this._accounts.add(newAccount);
        return true;
    }
}
