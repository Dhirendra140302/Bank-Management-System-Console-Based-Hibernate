package bank_management_system.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtil {

	private static EntityManagerFactory factory = Persistence.createEntityManagerFactory("dev");

	public static EntityManager getEntityManager() {
		return factory.createEntityManager();
	}

}
