public class CurrentAccount extends Account
{
    private static final double overdraftLimit = 500.0;

    public CurrentAccount(int AccountNumber, String Owner, double InitialBalance)
    {
        super(AccountNumber, Owner, InitialBalance);
    }

    @Override
    public String getAccountType()
    {
        return "Current";
    }

    @Override
    public double getAvailableBalance()
    {
        return super.getAvailableBalance() + overdraftLimit;
    }
}
