
public class sysUser
{
    private String userName;
    private double userMoney;
 

    public sysUser(String Name, double Money)
    {
        this.userName = Name;
        this.userMoney = Money;
     
    }

    public void setName(String Name)
    {
        this.userName = Name;
    }

    public String getName()
    {
        return this.userName;
    }

    public void setMoney(double Money)
    {
        if(Money >= 0)
        {
            this.userMoney = Money;
        }
        else
        {
            System.out.println("Cannot have a negative balance in the account. ");
        }
    }

    public double getMoney()
    {
        return this.userMoney;
    }
}
