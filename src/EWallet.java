public class EWallet {
   String name;
   String address;
   private double balance;


  public double getBalance(){

      return balance;
  }

  public double deposit(double amount){
      if(amount>=0){
          balance = balance + amount;
      }else{
          System.out.println("Invalid amount");
      }
      System.out.println(balance);
      return balance;
  }

  public double withdraw(double amount){
      if(balance>=amount){
          balance-=amount;
      }else{
          System.out.println("Invalid amount");
      }
      System.out.println(balance);
      return balance;
  }
    public EWallet(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
