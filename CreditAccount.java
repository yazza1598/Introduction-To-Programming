public class CreditAccount extends Account
{
    private double _creditLimit;

    public CreditAccount(int AccountNumber, String Owner, double InitialBalance, double CreditLimit)
    {
        super(AccountNumber, Owner, InitialBalance);
        this._creditLimit = CreditLimit;
    }

    @Override
    public String getAccountType()
    {
        return "Credit";
    }

    public double getCreditLimit()
    {
        return super.getAvailableBalance() + this._creditLimit;
    }

    @Override
    public double getAvailableBalance()
    {
        return super.getAvailableBalance() + this._creditLimit;
    }

    
}
