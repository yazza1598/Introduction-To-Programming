public class SysUser
{
    private String _userName;
    private double _userMoney;

    public SysUser(String Name, double Money)
    {
        this._userName = Name;
        this._userMoney = Money;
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

    public boolean setMoney(double Money)
    {
        if(Money >= 0)
        {
            this._userMoney = Money;
            return true;
        }
        
        return false;
    }

    public double getMoney()
    {
        return this._userMoney;
    }

}
