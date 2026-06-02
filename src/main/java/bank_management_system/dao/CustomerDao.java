package bank_management_system.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import bank_management_system.entity.Customer;
import bank_management_system.util.JpaUtil;

public class CustomerDao {

	// SAVE CUSTOMER
	public void saveCustomer(Customer customer) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		et.begin();

		em.persist(customer);

		et.commit();

		em.close();

		System.out.println("Customer Saved Successfully");
	}

	// FIND CUSTOMER
	public Customer findCustomer(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		Customer customer = em.find(Customer.class, id);

		em.close();

		return customer;
	}

	// VIEW ALL CUSTOMERS
	public List<Customer> getAllCustomers() {

		EntityManager em = JpaUtil.getEntityManager();

		List<Customer> customers = em.createQuery("from Customer", Customer.class).getResultList();

		em.close();

		return customers;
	}

	// UPDATE CUSTOMER
	public void updateCustomer(int id, Customer newCustomer) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Customer oldCustomer = em.find(Customer.class, id);

		if (oldCustomer != null) {

			oldCustomer.setName(newCustomer.getName());

			oldCustomer.setAddress(newCustomer.getAddress());

			oldCustomer.setPhone(newCustomer.getPhone());

			et.begin();

			em.merge(oldCustomer);

			et.commit();

			System.out.println("Customer Updated Successfully");

		} else {

			System.out.println("Customer Not Found");
		}

		em.close();
	}

	// DELETE CUSTOMER
	public void deleteCustomer(int id) {

		EntityManager em = JpaUtil.getEntityManager();

		EntityTransaction et = em.getTransaction();

		Customer customer = em.find(Customer.class, id);

		if (customer != null) {

			et.begin();

			em.remove(customer);

			et.commit();

			System.out.println("Customer Deleted Successfully");

		} else {

			System.out.println("Customer Not Found");
		}

		em.close();
	}
}