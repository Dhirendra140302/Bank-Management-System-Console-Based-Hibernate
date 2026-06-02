package bank_management_system.controller;

import java.util.List;
import java.util.Scanner;

import bank_management_system.dao.AccountDao;
import bank_management_system.dao.BankDao;
import bank_management_system.dao.BranchDao;
import bank_management_system.dao.CustomerDao;
import bank_management_system.dao.LoanDao;
import bank_management_system.entity.Account;
import bank_management_system.entity.Bank;
import bank_management_system.entity.Branch;
import bank_management_system.entity.Customer;
import bank_management_system.entity.Loan;

public class BankMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BankDao bankDao = new BankDao();
		BranchDao branchDao = new BranchDao();
		CustomerDao customerDao = new CustomerDao();
		AccountDao accountDao = new AccountDao();
		LoanDao loanDao = new LoanDao();

		while (true) {

			System.out.println("\n====================================");
			System.out.println("     BANK MANAGEMENT SYSTEM");
			System.out.println("====================================");

			System.out.println("1. Bank Management");
			System.out.println("2. Branch Management");
			System.out.println("3. Customer Management");
			System.out.println("4. Account Management");
			System.out.println("5. Loan Management");
			System.out.println("6. Exit");

			System.out.print("\nEnter Your Choice : ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:

				System.out.println("\n========== BANK MANAGEMENT ==========");

				System.out.println("1. Add Bank");
				System.out.println("2. View All Banks");
				System.out.println("3. Update Bank");
				System.out.println("4. Delete Bank");

				System.out.print("\nEnter Your Choice : ");

				int bankChoice = sc.nextInt();

				switch (bankChoice) {

				case 1:

					Bank bank = new Bank();

					System.out.print("Enter Bank Name : ");
					bank.setName(sc.next());

					System.out.print("Enter Bank Code : ");
					bank.setCode(sc.next());

					System.out.print("Enter Bank Address : ");
					bank.setAddress(sc.next());

					bankDao.saveBank(bank);

					System.out.println("\nBank Added Successfully");

					break;

				case 2:

					List<Bank> banks = bankDao.getAllBanks();

					System.out.println("\n========== BANK LIST ==========");

					for (Bank b : banks) {

						System.out.println(b);
					}

					break;

				case 3:

					System.out.print("Enter Bank ID : ");

					int bankId = sc.nextInt();

					Bank updateBank = new Bank();

					System.out.print("Enter New Bank Name : ");
					updateBank.setName(sc.next());

					System.out.print("Enter New Bank Code : ");
					updateBank.setCode(sc.next());

					System.out.print("Enter New Bank Address : ");
					updateBank.setAddress(sc.next());

					bankDao.updateBank(bankId, updateBank);

					System.out.println("\nBank Updated Successfully");

					break;

				case 4:

					System.out.print("Enter Bank ID : ");

					bankDao.deleteBank(sc.nextInt());

					System.out.println("\nBank Deleted Successfully");

					break;

				default:

					System.out.println("\nInvalid Choice");
				}

				break;

			case 2:

				System.out.println("\n========= BRANCH MANAGEMENT =========");

				System.out.println("1. Add Branch");
				System.out.println("2. View All Branches");
				System.out.println("3. Update Branch");
				System.out.println("4. Delete Branch");

				System.out.print("\nEnter Your Choice : ");

				int branchChoice = sc.nextInt();

				switch (branchChoice) {

				case 1:

					Branch branch = new Branch();

					System.out.print("Enter Branch Name : ");
					branch.setName(sc.next());

					System.out.print("Enter Branch Address : ");
					branch.setAddress(sc.next());

					System.out.print("Enter Bank ID : ");
					int bId = sc.nextInt();

					branchDao.saveBranch(branch, bId);

					System.out.println("\nBranch Added Successfully");

					break;

				case 2:

					List<Branch> branches = branchDao.getAllBranches();

					System.out.println("\n========= BRANCH LIST =========");

					for (Branch br : branches) {

						System.out.println(br);
					}

					break;

				case 3:

					System.out.print("Enter Branch ID : ");

					int brId = sc.nextInt();

					Branch updateBranch = new Branch();

					System.out.print("Enter New Branch Name : ");
					updateBranch.setName(sc.next());

					System.out.print("Enter New Branch Address : ");
					updateBranch.setAddress(sc.next());

					branchDao.updateBranch(brId, updateBranch);

					System.out.println("\nBranch Updated Successfully");

					break;

				case 4:

					System.out.print("Enter Branch ID : ");

					branchDao.deleteBranch(sc.nextInt());

					System.out.println("\nBranch Deleted Successfully");

					break;

				default:

					System.out.println("\nInvalid Choice");
				}

				break;

			case 3:

				System.out.println("\n======== CUSTOMER MANAGEMENT ========");

				System.out.println("1. Add Customer");
				System.out.println("2. View All Customers");
				System.out.println("3. Update Customer");
				System.out.println("4. Delete Customer");

				System.out.print("\nEnter Your Choice : ");

				int customerChoice = sc.nextInt();

				switch (customerChoice) {

				case 1:

					Customer customer = new Customer();

					System.out.print("Enter Customer Name : ");
					customer.setName(sc.next());

					System.out.print("Enter Customer Address : ");
					customer.setAddress(sc.next());

					System.out.print("Enter Customer Phone : ");
					customer.setPhone(sc.next());

					customerDao.saveCustomer(customer);

					System.out.println("\nCustomer Added Successfully");

					break;

				case 2:

					List<Customer> customers = customerDao.getAllCustomers();

					System.out.println("\n======== CUSTOMER LIST ========");

					for (Customer c : customers) {

						System.out.println(c);
					}

					break;

				case 3:

					System.out.print("Enter Customer ID : ");

					int cId = sc.nextInt();

					Customer updateCustomer = new Customer();

					System.out.print("Enter New Name : ");
					updateCustomer.setName(sc.next());

					System.out.print("Enter New Address : ");
					updateCustomer.setAddress(sc.next());

					System.out.print("Enter New Phone : ");
					updateCustomer.setPhone(sc.next());

					customerDao.updateCustomer(cId, updateCustomer);

					System.out.println("\nCustomer Updated Successfully");

					break;

				case 4:

					System.out.print("Enter Customer ID : ");

					customerDao.deleteCustomer(sc.nextInt());

					System.out.println("\nCustomer Deleted Successfully");

					break;

				default:

					System.out.println("\nInvalid Choice");
				}

				break;

			case 4:

				System.out.println("\n========= ACCOUNT MANAGEMENT =========");

				System.out.println("1. Add Account");
				System.out.println("2. View All Accounts");
				System.out.println("3. Update Account");
				System.out.println("4. Delete Account");

				System.out.print("\nEnter Your Choice : ");

				int accountChoice = sc.nextInt();

				switch (accountChoice) {

				case 1:

					Account account = new Account();

					System.out.print("Enter Account Type : ");
					account.setAccType(sc.next());

					System.out.print("Enter Initial Balance : ");
					account.setBalance(sc.nextDouble());

					System.out.print("Enter Branch ID : ");
					int branchId = sc.nextInt();

					System.out.print("Enter Customer ID : ");
					int customerId = sc.nextInt();

					accountDao.saveAccount(account, branchId, customerId);

					System.out.println("\nAccount Created Successfully");

					break;

				case 2:

					List<Account> accounts = accountDao.getAllAccounts();

					System.out.println("\n========= ACCOUNT LIST =========");

					for (Account a : accounts) {

						System.out.println(a);
					}

					break;

				case 3:

					System.out.print("Enter Account ID : ");

					int accId = sc.nextInt();

					Account updateAccount = new Account();

					System.out.print("Enter New Account Type : ");
					updateAccount.setAccType(sc.next());

					System.out.print("Enter New Balance : ");
					updateAccount.setBalance(sc.nextDouble());

					accountDao.updateAccount(accId, updateAccount);

					System.out.println("\nAccount Updated Successfully");

					break;

				case 4:

					System.out.print("Enter Account ID : ");

					accountDao.deleteAccount(sc.nextInt());

					System.out.println("\nAccount Deleted Successfully");

					break;

				default:

					System.out.println("\nInvalid Choice");
				}

				break;

			case 5:

				System.out.println("\n=========== LOAN MANAGEMENT ==========");

				System.out.println("1. Add Loan");
				System.out.println("2. View All Loans");
				System.out.println("3. Update Loan");
				System.out.println("4. Delete Loan");

				System.out.print("\nEnter Your Choice : ");

				int loanChoice = sc.nextInt();

				switch (loanChoice) {

				case 1:

					Loan loan = new Loan();

					System.out.print("Enter Loan Type : ");
					loan.setLoanType(sc.next());

					System.out.print("Enter Loan Amount : ");
					loan.setAmount(sc.nextDouble());

					System.out.print("Enter Branch ID : ");
					int branchId = sc.nextInt();

					System.out.print("Enter Customer ID : ");
					int customerId = sc.nextInt();

					loanDao.saveLoan(loan, branchId, customerId);

					System.out.println("\nLoan Added Successfully");

					break;

				case 2:

					List<Loan> loans = loanDao.getAllLoans();

					System.out.println("\n=========== LOAN LIST ==========");

					for (Loan l : loans) {

						System.out.println(l);
					}

					break;

				case 3:

					System.out.print("Enter Loan ID : ");

					int loanId = sc.nextInt();

					Loan updateLoan = new Loan();

					System.out.print("Enter New Loan Type : ");
					updateLoan.setLoanType(sc.next());

					System.out.print("Enter New Loan Amount : ");
					updateLoan.setAmount(sc.nextDouble());

					loanDao.updateLoan(loanId, updateLoan);

					System.out.println("\nLoan Updated Successfully");

					break;

				case 4:

					System.out.print("Enter Loan ID : ");

					loanDao.deleteLoan(sc.nextInt());

					System.out.println("\nLoan Deleted Successfully");

					break;

				default:

					System.out.println("\nInvalid Choice");
				}

				break;

			case 6:

				System.out.println("\nThank You For Using Bank Management System");

				System.out.println("Application Closed Successfully");

				System.exit(0);

			default:

				System.out.println("\nInvalid Main Menu Choice");
			}
		}
	}
}
