//package com.carconnect.customer.repo;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.carconnect.customer.entity.LoginUser;
//
//import jakarta.persistence.Query;
//
//@Repository
//@Transactional
//public class LoginUserRepoImpl implements LoginUserRepo {
//
//    @Autowired
//    private SessionFactory factory;
//
//    private Session getSession() {
//        Session session = factory.getCurrentSession();
//        if (session == null) {
//            session = factory.openSession();
//        }
//        return session;
//    }
//
//    /**
//     * ✅ Creates new user if username does not already exist
//     */
//    @Override
//    public void createUser(LoginUser user) {
//        // Check if user already exists
//        Optional<LoginUser> existingUser = findByUsername(user.getUsername());
//        if (existingUser.isPresent()) {
//            throw new RuntimeException("Username already exists: " + user.getUsername());
//        }
//
//        getSession().persist(user);
//    }
//
//    /**
//     * ✅ Validate user credentials (username + password)
//     */
//    @Override
//    public Optional<LoginUser> validateUser(String username, String password) {
//        String hql = "FROM LoginUser WHERE username = :username AND password = :password";
//        Query query = getSession().createQuery(hql);
//        query.setParameter("username", username);
//        query.setParameter("password", password);
//
//        List<LoginUser> result = query.getResultList();
//        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
//    }
//
//    /**
//     * ✅ Fetch user by ID
//     */
//    @Override
//    public Optional<LoginUser> getUserById(Long userId) {
//        LoginUser user = getSession().get(LoginUser.class, userId);
//        return Optional.ofNullable(user);
//    }
//
//    /**
//     * ✅ Check if username already exists
//     */
//    @Override
//    public Optional<LoginUser> findByUsername(String username) {
//        String hql = "FROM LoginUser WHERE username = :username";
//        Query query = getSession().createQuery(hql);
//        query.setParameter("username", username);
//
//        List<LoginUser> result = query.getResultList();
//        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
//    }
//}