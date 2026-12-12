import java.util.ArrayList; 

public class SysUser
{
    private String _userName;
    private ArrayList<Account> _accounts = new ArrayList<Account>();

    public SysUser(String Name)
    {
        this._userName = Name;
    }
    
    public SysUser()
    {    
    }

    public void setName(String Name)
    {
        this._userName = Name;
    }

    public String getName()
    {
        return this._userName;
    }

    public Account GetAccount(int index)
    {
        if(index < 0 || index >= _accounts.size())
        {
            return null;
        }

        return this._accounts.get(index);
    }

    public int GetAccountCount()
    {
        return this._accounts.size();
    }

    public ArrayList<Account> GetAllAccounts()
    {
        return this._accounts;
    }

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
