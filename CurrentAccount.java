public class CurrentAccount extends Account
{
    private static final double overdraftLimit = 500.0;

    // Constructor for the CurrentAccount class, initializing account properties
    public CurrentAccount(int AccountNumber, String Owner, double InitialBalance)
    {
        // Call the superclass constructor to initialize account properties
        super(AccountNumber, Owner, InitialBalance);
    }

    // Override the getAccountType method to return "Current"
    @Override
    public String getAccountType()
    {
        return "Current";
    }

    // Override the getAvailableBalance method to include the overdraft limit in the available balance
    @Override
    public double getAvailableBalance()
    {
        return super.getAvailableBalance() + overdraftLimit;
    }
}
