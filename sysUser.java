import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sysUser
{
    private String userName;
    private int userMoney;
    public List<String> userArray = new ArrayList<>(Arrays.asList());

    public sysUser(String Name, int Money, List<String> users)
    {
        this.userName = Name;
        this.userMoney = Money;
        this.userArray = users;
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
