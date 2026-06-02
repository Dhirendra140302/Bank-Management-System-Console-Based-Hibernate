package bank_management_system.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import bank_management_system.entity.Bank;
import bank_management_system.entity.Branch;
import bank_management_system.util.JpaUtil;

public class BranchDao {

	// SAVE BRANCH
	public void saveBranch(Branch branch, int bankId) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Bank bank = em.find(Bank.class, bankId);

		if (bank != null) {

			branch.setBank(bank);

			et.begin();

			em.persist(branch);

			et.commit();

			System.out.println("Branch Saved Successfully");

		} else {

			System.out.println("Bank Not Found");
		}

		em.close();
	}

	// FIND BRANCH
	public Branch findBranch(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		Branch branch = em.find(Branch.class, id);

		em.close();

		return branch;
	}

	// VIEW ALL BRANCHES
	public List<Branch> getAllBranches() {

		EntityManager em = JpaUtil.getEntityManager();

		List<Branch> branches = em.createQuery("from Branch", Branch.class).getResultList();

		em.close();

		return branches;
	}

	// UPDATE BRANCH
	public void updateBranch(int id, Branch newBranch) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Branch oldBranch = em.find(Branch.class, id);

		if (oldBranch != null) {

			oldBranch.setName(newBranch.getName());

			oldBranch.setAddress(newBranch.getAddress());

			et.begin();

			em.merge(oldBranch);

			et.commit();

			System.out.println("Branch Updated Successfully");

		} else {

			System.out.println("Branch Not Found");
		}

		em.close();
	}

	// DELETE BRANCH
	public void deleteBranch(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Branch branch = em.find(Branch.class, id);

		if (branch != null) {

			et.begin();

			em.remove(branch);

			et.commit();

			System.out.println("Branch Deleted Successfully");

		} else {

			System.out.println("Branch Not Found");
		}

		em.close();
	}
}