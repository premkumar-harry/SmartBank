package model;


public abstract class BankAccount {
    private static int accountCounter = 1001;

    private final String accountNumber;
    private final CustomerProfile profile;
    protected double balance;
    private final String[] history = new String[100];
    private int historyCount = 0;

    public BankAccount(CustomerProfile profile, double initialDeposit){
        this.accountNumber = "Acc" + accountCounter++;
        this.profile = profile;
        this.balance = initialDeposit > 0 ? initialDeposit :0 ;
        addHistory("Account Opened | Opening Bal : Rs." + this.balance);
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public CustomerProfile getProfile() {
        return profile;
    }
    public double getBalance(){
        return balance;
    }

    protected final void addHistory(String entry){
        if (historyCount < history.length){
            history[historyCount++] = entry;
        }
    }
    public void deposit(double amount){
        if (amount<=0) {
            System.out.println("--> Invalid deposit amount");
            return;
        }
        balance += amount;
        addHistory("DEPOSIT: +Rs. " + amount +" | Bal: Rs." + balance);
        System.out.println("-->Deposited Rs. " + amount + " | Closing Balance Rs." + balance);

    }
    public void depositMultiple(double...amount){
        for (double amt : amount){
            deposit(amt);
        }
    }
    public abstract boolean withdraw(double amount);
    public abstract String getAccountType();

    public void displayReceipt(String title){
        System.out.println("\n+-----------------------------------------------+");
        System.out.printf(" ", title);
        System.out.println(" Account No   : "+ accountNumber);
        System.out.println(" Account Type : "+ getAccountType());
        System.out.println(" Holder Name  : "+ profile.getName());
        System.out.println(" Occupation   : "+ profile.getOccupation());
        System.out.println(" Phone        : "+ profile.getPhone());
        System.out.println(" Address      : "+ profile.getAddress());
        System.out.println(" Income       : Rs. "+ profile.getIncome());
        System.out.println(" Closing Bal  : RS. "+ balance);
        System.out.println("+___________________________________________________+");
    }
    // Mini Statement : 
    public void printHistory(){
        System.out.println("\n---Mini Statement ("+ accountNumber + ")---");
        for (int i = 0; i < historyCount; i ++){
            System.out.println((i+1) + ". " + history[i] );
        }
        
        
        






























































































































































    }
}


