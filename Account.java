public abstract class Account
{
    private int _accountNumber;
    private String _owner;
    private double _balance;
    
    public Account(int AccountNumber, String Owner, double InitialBalance)
    {
        this._accountNumber = AccountNumber;
        this._owner = Owner;
        this._balance = InitialBalance;
    }

    public int getAccountNumber()
    {
        return this._accountNumber;
    }

    public String getOwner()
    {
        return this._owner;
    }

    public double getBalance()
    {
        return this._balance;
    }

    public abstract String getAccountType();

    public double getAvailableBalance()
    {
        return this._balance;
    }

    private boolean isValidAmount(double Amount)
    {
        return !Double.isNaN(Amount) && !Double.isInfinite(Amount) && Amount > 0;
    }

    public boolean Deposit(double Amount)
    {
        if(isValidAmount(Amount))
        {
            this._balance = this._balance + Amount;
            return true;
        }
        return false;
    }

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

