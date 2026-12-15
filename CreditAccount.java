public class CreditAccount extends Account
{
    private double _creditLimit;

    // Constructor for the CreditAccount class, initializing account properties and credit limit
    public CreditAccount(int AccountNumber, String Owner, double InitialBalance, double CreditLimit)
    {
        // Call the superclass constructor to initialize account properties
        super(AccountNumber, Owner, InitialBalance);
        this._creditLimit = CreditLimit;
    }

    // Override the getAccountType method to return "Credit"
    @Override
    public String getAccountType()
    {
        return "Credit";
    }

    // Getter method for the credit limit
    public double getCreditLimit()
    {
        return this._creditLimit;
    }

    // Override the getAvailableBalance method to include the credit limit in the available balance
    @Override
    public double getAvailableBalance()
    {
        return super.getAvailableBalance() + this._creditLimit;
    }

    
}
