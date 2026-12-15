public class SavingsAccount extends Account
{
    private double _interestRate;

    // Constructor for the SavingsAccount class, initializing account properties and interest rate
    public SavingsAccount(int AccountNumber, String Owner, double InitialBalance, double InterestRate)
    {
        // Call the superclass constructor to initialize account properties
        super(AccountNumber, Owner, InitialBalance);
        this._interestRate = InterestRate;
    }

    // Override the getAccountType method to return "Savings"
    @Override
    public String getAccountType()
    {
        return "Savings";
    }

    // Getter method for the interest rate
    public double getInterestRate()
    {
        return this._interestRate;
    }
}
