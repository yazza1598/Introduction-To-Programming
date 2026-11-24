import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DigitalArtefact 
{
    Scanner myScanner = new Scanner(System.in);
    ArrayList<sysUser> userArray = new ArrayList<sysUser>();
    String userName;
    int userMoney;
    String existingMember;
    int menuChoice = 0;
    String cont = "";

    public static void main(String[] args)
    {
        sysUser mm = new sysUser();
        mm.createUser();
    }
}