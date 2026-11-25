import java.util.ArrayList;
import java.util.Scanner;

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

    public void setMoney(double Money)
    {
        if(Money >= 0)
        {
            this._userMoney = Money;
        }
        else
        {
            System.out.println("Cannot have a negative balance in the account. ");
        }
    }

    public double getMoney()
    {
        return this._userMoney;
    }

}
