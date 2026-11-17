
public class sysUser
{
    private String userName;
    private int userMoney;
 

    public sysUser(String Name, int Money)
    {
        this.userName = Name;
        this.userMoney = Money;
     
    }

    public void setName(String Name)
    {
        this.userName = Name;
    }

    public String getName(String Name)
    {
        return this.userName;
    }

    public void setMoney(int Money)
    {
        this.userMoney = Money;
    }

    public int getName(int Money)
    {
        return this.userMoney;
    }
}
