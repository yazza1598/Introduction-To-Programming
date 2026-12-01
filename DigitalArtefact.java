import java.util.ArrayList;
import java.util.Scanner;

public class DigitalArtefact 
{
    Scanner myScanner = new Scanner(System.in);
    ArrayList<SysUser> userArray = new ArrayList<SysUser>();
    String userName;
    int userMoney;
    String existingMember;
    int menuChoice = 0;
    String cont = "";

    public static void main(String[] args)
    {
        MainLoopMenu run = new MainLoopMenu();
        run.UserExistence();
    }
}