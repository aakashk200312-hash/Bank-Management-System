package com.Bank;

import com.Bank.entity.Account;
import com.Bank.service.BankDAOImpl;
import com.Bank.service.IBankService;
import com.Bank.util.InputUtil;


public class Main {
	public static void main(String[] args) throws Exception {
		
		IBankService service = new BankDAOImpl();
		
		try {
			while(true) {
				System.out.println("1. Create Account:  ");
				System.out.println("2. View Account:  ");
				System.out.println("3. Update Account: ");
				System.out.println("4. Delete Account: ");
				System.out.println("5. Search Account: ");
				System.out.println("6. Deposit Money: ");
				System.out.println("7. Withdraw Money: ");
				System.out.println("8. Exit!");
				
				System.out.println("Enter Choice: ");
				int choice = Integer.parseInt(InputUtil.br.readLine());
				
				switch(choice) {
				
				case 1:
					System.out.println("Enter Name: ");
					String name = InputUtil.br.readLine();
					
					System.out.println("Enter Aadhar Number: ");
					String aadhar = InputUtil.br.readLine();
					
					System.out.println("Enter Pan Number: ");
					String pan = InputUtil.br.readLine();
					
					System.out.println("Enter Balance(Minimum 500): ");
					Double balance = Double.parseDouble(InputUtil.br.readLine());
					
					if(balance < 500) {
						System.out.println("Account cannot be created. Minimum balance is 500.");
						break;
						
					}
					
					  Account acc = new Account(choice, name, aadhar, pan,  balance);
                      acc.setname(name);
                      acc.setbalance(balance);

                      service.addAccount(acc);

                        
					break;
					
				case 2:
					service.viewAccounts();
					break;
					
				case 3:
					 System.out.println("Enter Account Number:");
                     int accNo = Integer.parseInt(InputUtil.br.readLine());

                     System.out.println("Enter New Balance:");
                     double newBalance = Double.parseDouble(InputUtil.br.readLine());

                     service.updateBalance(accNo, newBalance);
                     break;
					
					
				case 4:
					System.out.println("Enter Account Number to Delete: ");
					int deleteAcc = Integer.parseInt(InputUtil.br.readLine());
                    
					service.deleteAccount(deleteAcc);		
							break;
					
				case 5:
					
					System.out.println("Enter Account Number to Search: ");
					int searchAcc = Integer.parseInt(InputUtil.br.readLine());
					
					service.searchAccount(searchAcc);
					break;
					
				case 6:
					
					System.out.println("Enter Account Number: ");
					int depAcc = Integer.parseInt(InputUtil.br.readLine());
					
					System.out.println("Enter Deposit Amount: ");
					Double depAmt = Double.parseDouble(InputUtil.br.readLine());
					
					service.deposit(depAcc, depAmt);
					System.out.println("Money deposited successfully!");
					break;
					
				case 7:
					System.out.println("Enter Account Number: ");
					int witAcc = Integer.parseInt(InputUtil.br.readLine());
					
					System.out.println("Enter Withdrawl Amount: ");
					Double witAmt = Double.parseDouble(InputUtil.br.readLine());
					
					service.withdraw(witAcc, witAmt);
					break;
					
                case 8:
                    System.out.println("Thank you for using Bank System");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");	
					
					
					
					
				}
				
			}
		}catch (Exception e) {
            System.out.println(e.getMessage());
		
			}

}
}
