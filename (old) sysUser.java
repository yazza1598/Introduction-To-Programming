import java.util.ArrayList;
import java.util.Scanner;

public class sysUser
{
    private String _userName;
    private double _userMoney;
    private String _existingMember;
    private ArrayList<sysUser> _userArray = new ArrayList<sysUser>();

    public sysUser(String Name, double Money, String existingMember)
    {
        this._userName = Name;
        this._userMoney = Money;
        this._existingMember = existingMember;
    }
    
    public sysUser()
    {    
        this._existingMember = "";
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

    public void createUser()
    {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter your full name (First Name and Surname): ");
        _userName = myScanner.nextLine();
        System.out.println("How much do you have to start in your account? (£) ");
        _userMoney = myScanner.nextInt();
        myScanner.nextLine();
    }

}
