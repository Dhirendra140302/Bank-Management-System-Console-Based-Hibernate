package bank_management_system.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import bank_management_system.entity.Bank;
import bank_management_system.util.JpaUtil;

public class BankDao {

	// SAVE BANK
	public void saveBank(Bank bank) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		et.begin();

		em.persist(bank);

		et.commit();

		em.close();

		System.out.println("Bank Saved Successfully");
	}

	// FIND BANK BY ID
	public Bank findBank(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		Bank bank = em.find(Bank.class, id);

		em.close();

		return bank;
	}

	// VIEW ALL BANKS
	public List<Bank> getAllBanks() {

		EntityManager em = JpaUtil.getEntityManager();

		List<Bank> banks = em.createQuery("from Bank", Bank.class).getResultList();

		em.close();

		return banks;
	}

	// UPDATE BANK
	public void updateBank(int id, Bank newBank) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Bank oldBank = em.find(Bank.class, id);

		if (oldBank != null) {

			oldBank.setName(newBank.getName());

			oldBank.setCode(newBank.getCode());

			oldBank.setAddress(newBank.getAddress());

			et.begin();

			em.merge(oldBank);

			et.commit();

			System.out.println("Bank Updated Successfully");

		} else {

			System.out.println("Bank Not Found");
		}

		em.close();
	}

	// DELETE BANK
	public void deleteBank(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Bank bank = em.find(Bank.class, id);

		if (bank != null) {

			et.begin();

			em.remove(bank);

			et.commit();

			System.out.println("Bank Deleted Successfully");

		} else {

			System.out.println("Bank Not Found");
		}

		em.close();
	}
}