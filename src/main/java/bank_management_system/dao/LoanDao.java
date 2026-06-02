package bank_management_system.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import bank_management_system.entity.Branch;
import bank_management_system.entity.Customer;
import bank_management_system.entity.Loan;
import bank_management_system.util.JpaUtil;

public class LoanDao {

	// SAVE LOAN
	public void saveLoan(Loan loan, int branchId, int customerId) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Branch branch = em.find(Branch.class, branchId);

		Customer customer = em.find(Customer.class, customerId);

		if (branch != null && customer != null) {

			loan.setBranch(branch);

			List<Customer> customers = new ArrayList<>();

			customers.add(customer);

			loan.setCustomers(customers);

			et.begin();

			em.persist(loan);

			et.commit();

			System.out.println("Loan Saved Successfully");

		} else {

			System.out.println("Branch or Customer Not Found");
		}

		em.close();
	}

	// FIND LOAN
	public Loan findLoan(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		Loan loan = em.find(Loan.class, id);

		em.close();

		return loan;
	}

	// VIEW ALL LOANS
	public List<Loan> getAllLoans() {

		EntityManager em = JpaUtil.getEntityManager();

		List<Loan> loans = em.createQuery("from Loan", Loan.class).getResultList();

		em.close();

		return loans;
	}

	// UPDATE LOAN
	public void updateLoan(int id, Loan newLoan) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Loan oldLoan = em.find(Loan.class, id);

		if (oldLoan != null) {

			oldLoan.setLoanType(newLoan.getLoanType());

			oldLoan.setAmount(newLoan.getAmount());

			et.begin();

			em.merge(oldLoan);

			et.commit();

			System.out.println("Loan Updated Successfully");

		} else {

			System.out.println("Loan Not Found");
		}

		em.close();
	}

	// DELETE LOAN
	public void deleteLoan(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Loan loan = em.find(Loan.class, id);

		if (loan != null) {

			et.begin();

			em.remove(loan);

			et.commit();

			System.out.println("Loan Deleted Successfully");

		} else {

			System.out.println("Loan Not Found");
		}

		em.close();
	}
}