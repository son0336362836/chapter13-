package murach.data;

import java.util.List;
import java.util.function.ToIntFunction;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import murach.business.User;

public class UserDB {

    public static int insert(User user) {
        return inTransaction(em -> {
            em.persist(user);
            return 1;
        });
    }

    public static int update(User user) {
        return inTransaction(em -> {
            User existing = findExisting(em, user);
            if (existing == null) {
                return 0;
            }
            if (user.getUserId() == null) {
                // The original JDBC callers can identify a user by email alone.
                existing.setFirstName(user.getFirstName());
                existing.setLastName(user.getLastName());
            } else {
                em.merge(user);
            }
            return 1;
        });
    }

    public static int delete(User user) {
        return inTransaction(em -> {
            User existing = findExisting(em, user);
            if (existing == null) {
                return 0;
            }
            em.remove(existing);
            return 1;
        });
    }

    private static User findExisting(EntityManager em, User user) {
        return user.getUserId() == null
                ? selectUser(em, user.getEmail())
                : em.find(User.class, user.getUserId());
    }

    public static User getUserById(long userId) {
        try (EntityManager em = DBUtil.getEmFactory().createEntityManager()) {
            return em.find(User.class, userId);
        }
    }

    public static boolean emailExists(String email) {
        return selectUser(email) != null;
    }

    public static User selectUser(String email) {
        try (EntityManager em = DBUtil.getEmFactory().createEntityManager()) {
            return selectUser(em, email);
        }
    }

    private static User selectUser(EntityManager em, String email) {
        TypedQuery<User> query = em.createQuery(
                "SELECT u FROM User u WHERE u.email = :email", User.class);
        query.setParameter("email", email);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public static List<User> selectUsers() {
        try (EntityManager em = DBUtil.getEmFactory().createEntityManager()) {
            return em.createQuery("SELECT u FROM User u ORDER BY u.userId", User.class)
                    .getResultList();
        }
    }

    private static int inTransaction(ToIntFunction<EntityManager> operation) {
        try (EntityManager em = DBUtil.getEmFactory().createEntityManager()) {
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                int affected = operation.applyAsInt(em);
                transaction.commit();
                return affected;
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }
}
