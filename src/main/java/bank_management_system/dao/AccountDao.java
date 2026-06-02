package bank_management_system.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import bank_management_system.entity.Account;
import bank_management_system.entity.Branch;
import bank_management_system.entity.Customer;
import bank_management_system.util.JpaUtil;

public class AccountDao {

	// SAVE ACCOUNT
	public void saveAccount(Account account, int branchId, int customerId) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Branch branch = em.find(Branch.class, branchId);

		Customer customer = em.find(Customer.class, customerId);

		if (branch != null && customer != null) {

			account.setBranch(branch);

			List<Customer> customers = new ArrayList<>();

			customers.add(customer);

			account.setCustomers(customers);

			et.begin();

			em.persist(account);

			et.commit();

			System.out.println("Account Saved Successfully");

		} else {

			System.out.println("Branch or Customer Not Found");
		}

		em.close();
	}

	// FIND ACCOUNT
	public Account findAccount(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		Account account = em.find(Account.class, id);

		em.close();

		return account;
	}

	// VIEW ALL ACCOUNTS
	public List<Account> getAllAccounts() {

		EntityManager em = JpaUtil.getEntityManager();

		List<Account> accounts = em.createQuery("from Account", Account.class).getResultList();

		em.close();

		return accounts;
	}

	// UPDATE ACCOUNT
	public void updateAccount(int id, Account newAccount) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Account oldAccount = em.find(Account.class, id);

		if (oldAccount != null) {

			oldAccount.setAccType(newAccount.getAccType());

			oldAccount.setBalance(newAccount.getBalance());

			et.begin();

			em.merge(oldAccount);

			et.commit();

			System.out.println("Account Updated Successfully");

		} else {

			System.out.println("Account Not Found");
		}

		em.close();
	}

	// DELETE ACCOUNT
	public void deleteAccount(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Account account = em.find(Account.class, id);

		if (account != null) {

			et.begin();

			em.remove(account);

			et.commit();

			System.out.println("Account Deleted Successfully");

		} else {

			System.out.println("Account Not Found");
		}

		em.close();
	}
}