public abstract class Account
{
    private int _accountNumber;
    private String _owner;
    private double _balance;
    
    // Constructor for the Account class
    public Account(int AccountNumber, String Owner, double InitialBalance)
    {
        this._accountNumber = AccountNumber;
        this._owner = Owner;
        this._balance = InitialBalance;
    }

    // Getter methods for account properties
    public int getAccountNumber()
    {
        return this._accountNumber;
    }

    // Getter method for the account owner
    public String getOwner()
    {
        return this._owner;
    }

    // Getter method for the account balance
    public double getBalance()
    {
        return this._balance;
    }

    // Abstract method to get the account type, to be implemented by subclasses
    public abstract String getAccountType();

    // Method to get the available balance, can be overridden by subclasses
    public double getAvailableBalance()
    {
        return this._balance;
    }

    // Private method to validate the amount for deposit and withdrawal
    private boolean isValidAmount(double Amount)
    {
        return !Double.isNaN(Amount) && !Double.isInfinite(Amount) && Amount > 0;
    }

    // Method to deposit an amount into the account
    public boolean Deposit(double Amount)
    {
        if(isValidAmount(Amount))
        {
            this._balance = this._balance + Amount;
            return true;
        }
        return false;
    }

    // Method to withdraw an amount from the account
    public boolean Withdraw(double Amount)
    {
        if(isValidAmount(Amount) && Amount <= getAvailableBalance())
        {
            this._balance = this._balance - Amount;
            return true;
        }
        return false;
    }
}

