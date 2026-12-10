public class SavingsAccount extends Account
{
    private double _interestRate;

    public SavingsAccount(int AccountNumber, String Owner, double InitialBalance, double InterestRate)
    {
        super(AccountNumber, Owner, InitialBalance);
        this._interestRate = InterestRate;
    }

    @Override
    public String getAccountType()
    {
        return "Savings";
    }

    public double getInterestRate()
    {
        return this._interestRate;
    }
}
