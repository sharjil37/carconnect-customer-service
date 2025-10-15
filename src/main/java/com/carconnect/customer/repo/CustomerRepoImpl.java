//package com.carconnect.customer.repo;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.function.Function;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Example;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.carconnect.customer.entity.Car;
//import com.carconnect.customer.entity.Customer;
//import com.carconnect.customer.entity.LoginUser;
//
//import jakarta.persistence.TypedQuery;
//import jakarta.persistence.criteria.CriteriaBuilder;
//import jakarta.persistence.criteria.CriteriaQuery;
//import jakarta.persistence.criteria.Root;
//
//
//@Repository
//@Transactional
//public class CustomerRepoImpl implements CustomerRepo{
//
//	@Autowired
//	SessionFactory factory;
//	
//	private Session getSession() {
//		Session session = factory.getCurrentSession();
//		if(session == null) {
//			session = factory.openSession();
//		}
//		return session;
//	}
//	
//	@Override
//	public void addCustomer(Customer c) {
//		// TODO Auto-generated method stub
//		getSession().merge(c);
//	}
//
//	@Override
//    public Customer getCustomerById(Long id) {
//        return getSession().get(Customer.class, id);
//    }
//	
//	@Override
//	public Customer createCustomerForUser(LoginUser user, String firstName, String lastName, String contactNum, List<Car> cars) {
//		Session session = getSession();
//
//        // Reattach LoginUser
//        LoginUser managedUser = session.get(LoginUser.class, user.getUserId());
//        if (managedUser == null) {
//            throw new RuntimeException("LoginUser not found or detached");
//        }
//
//        // Check if Customer already exists
//        Customer existingCustomer = session.get(Customer.class, managedUser.getUserId());
//        if (existingCustomer != null) {
//            throw new RuntimeException("Customer already exists for this user");
//        }
//
//        // Create Customer
//        Customer customer = new Customer();
//        customer.setLoginUser(managedUser);
//        customer.setFirstName(firstName);
//        customer.setLastName(lastName);
//        customer.setCotactNum(contactNum);
//
//        if (cars != null) {
//            for (Car car : cars) {
//                customer.addCar(car);
//            }
//        }
//	    session.persist(customer);
//	    return customer;
//	}
//
//
//    
//	@Override
//	public List<Customer> getAllCustomers() {
//		// TODO Auto-generated method stub
//		CriteriaBuilder cb = getSession().getCriteriaBuilder();
//		
//		CriteriaQuery<Customer> cq = cb.createQuery(Customer.class);
//	    Root<Customer> rootEntry = cq.from(Customer.class);
//	    CriteriaQuery<Customer> all = cq.select(rootEntry);
//
//	    TypedQuery<Customer> allQuery = getSession().createQuery(all);
//	    return allQuery.getResultList();
//	}
//
//}
