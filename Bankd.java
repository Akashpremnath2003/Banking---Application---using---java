import java.util.*;
class Account
{
	int accnumber;
	double balance;
	Account()
	{
		accnumber=0;
		balance=0;
	}
	Account(int accnumber,double balance)
	{
		this.accnumber=accnumber;
		this.balance=balance;
	}
}
class SBAccount extends Account
{
	SBAccount()
	{
		super();
	}
	SBAccount(int accnumber,double balance)
	{
		super(accnumber,balance);
	}
	void deposit(double amount)
	{
		if(amount>0)
		{
			System.out.println("Balance:"+balance);
			System.out.println("amount added:"+amount);
			balance=balance+amount;
			System.out.println("Current balance:"+balance);
		}
		else
		{
			System.out.println("invalid amount");
		}
	}
	void withdraw(double amount)
	{
		if(balance-amount>1000)
		{
			System.out.println("Balance:"+balance);
			System.out.println("amount withdraw :"+amount);
			balance=balance-amount;
			System.out.println("Current balance:"+balance);
		}
		else
		{
			System.out.println("Insufficient balance");
		}
	}
	void calc_interest()
	{
		System.out.println("Balance:"+balance);
		double interest=balance*4/100;
		balance=balance+interest;
		System.out.println("Current balance"+balance);
	}
}
class FDAccount extends Account
{
	int period;
	FDAccount()
	{
		super();
	}
	FDAccount(int accnumber,int period,double balance)
	{
			super(accnumber,balance);
			System.out.println("Account no:"+accnumber);
			System.out.println("Balance:"+balance);
			System.out.println("period"+period);
	}
	double calc_interest()
	{
		return balance * 8.25 * period / (12 * 100);
	}
	void close()
	{
		System.out.println("Balance:"+balance);
		System.out.println("calc_interest:"+calc_interest());
		balance=balance+calc_interest();
		System.out.println("current balance:"+balance);
	}
}
class Customer
{
	int cust_id;
	String name;
	String address;
	SBAccount sb;
	FDAccount fd;
	int sbid=12345;
	int fdid=98765;
	Scanner sc=new Scanner(System.in);
	double amount;
	int period;
	Customer()
	{
		cust_id=0;
		name=null;
		address=null;
	}
	Customer(int cust_id,String name,String address)
	{
		this.cust_id=cust_id;
		this.name=name;
		this.address=address;
	}
	void createAccount(int type)
	{
		if(type==1)
		{
			System.out.println("Enter intial amount to SBAccount:");
			amount=sc.nextDouble();		
			sb=new SBAccount(sbid++,amount);
		}
		else if(type==2)
		{
			System.out.println("Enter intial amount to FDAccount and period:");
			amount=sc.nextDouble();
			period=sc.nextInt();
			fd=new FDAccount(fdid++,period,amount);
		}
		else
		{
			System.out.println("Invalid type");
		}
	}
	void transaction(int type)
	{
		if(type==1)
		{
			System.out.println("Enter amount to be deposite:");
			amount=sc.nextDouble();
			sb.deposit(amount);
		}
		else if(type==2)
		{
			System.out.println("Enter amount to withdraw:");
			amount=sc.nextDouble();
			sb.withdraw(amount);
		}
		else if(type==3)
			sb.calc_interest();
		else if(type==4)
			fd.close();
		else
			System.out.println("Invalid type");
	}
}
class Driver
{
	public static void main(String[] args)
	{
		Customer a[]=new Customer[5];
		Scanner sc=new Scanner(System.in);
		int i=0,ch1,ch2,ch3;
		int type;
		do{
			System.out.println("Siumren Bank");
			System.out.println("Account Creation");
			System.out.println("Enter 1 for SB");
			System.out.println("Enter 2 for FD");
			System.out.println("Enter 3 for Exit");
			System.out.println("Enter ch:");
			ch1=sc.nextInt();
			int x;
			switch(ch1){
				case 1:
					do{
						System.out.println("Simren Bank");
						System.out.println("New SB Account--1");
						System.out.println("Amount deposite--2");
						System.out.println("Amount withdraw--3");
						System.out.println("calc_interst--4");
						System.out.println("Exit--5");
						System.out.println("Enter your choice:");
						ch2=sc.nextInt();
						switch(ch2)
						{
							case 1:
								System.out.println("Enter name,address:");
								String name=sc.nextLine();
								sc.nextLine();
								String address=sc.nextLine();
								a[i]=new Customer(i,name,address);
								a[i].createAccount(1);
								System.out.println("Your account is created sucessfull");
								System.out.println("Your Customer id: "+i); 
								i++;
								break;
							case 2:
								System.out.println("enter your of cust id:");
								x=sc.nextInt();
								a[x].transaction(1);
								break;
							case 3:
								System.out.println("enter your of cust id:");
								x=sc.nextInt();
								a[x].transaction(2);
								break;
							case 4:
								System.out.println("enter your of cust id:");
								x=sc.nextInt();
								a[x].transaction(3);
								break;
							case 5:
								break;
							default:
								System.out.println("Invalid choice");
						}
					}while(ch2!=5);
					break;
				case 2:
					do{
						i=0;
						System.out.println("Simren Bank");
						System.out.println("Account Creation for FD--1:");
						System.out.println("Close--2");
						System.out.println("Exit--3");
						System.out.println("Enter choise:");	
						ch3=sc.nextInt();
						switch(ch3)
						{
								case 1:
								System.out.println("Enter name,address:");
								String name=sc.nextLine();
								sc.nextLine();
								String address=sc.nextLine();
								a[i]=new Customer(i,name,address);
								a[i].createAccount(2);
								i++;
								break;
								case 2:
									System.out.println("enter your of cust id:");
									x=sc.nextInt();
									a[x].transaction(4);
									break;
								case 3:
									break;
								default:
									System.out.println("Invalid choice");
						}
					}while(ch3!=3);
				break;
				case 3:
					break;
				default:
					System.out.println("Invalid choice");
			}
		}while(ch1!=3);
	}
}

	
			
		 

	

		

		
	



		