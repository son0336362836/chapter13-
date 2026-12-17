package murach;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.persistence.PersistenceException;
import murach.business.User;
import murach.data.ConnectionPool;
import murach.data.DBUtil;
import murach.data.UserDB;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

class JpaUserDBTest {

    @AfterAll
    static void closeFactory() {
        DBUtil.closeEmFactory();
    }

    @Test
    void userCrudUsesGeneratedIdAndNamedEmailParameter() {
        User user = new User("An", "Nguyễn", "an.nguyen@example.com");
        assertFalse(UserDB.emailExists(user.getEmail()));
        assertTrue(UserDB.emailExists("jsmith@gmail.com"));
        assertEquals(1, UserDB.insert(user));
        assertNotNull(user.getUserId());
        assertTrue(UserDB.emailExists(user.getEmail()));

        User fetched = UserDB.selectUser(user.getEmail());
        assertEquals(user.getUserId(), fetched.getUserId());
        assertEquals("Nguyễn", fetched.getLastName());
        fetched.setFirstName("Minh");
        assertEquals(1, UserDB.update(fetched));
        assertEquals("Minh", UserDB.getUserById(user.getUserId()).getFirstName());
        assertTrue(UserDB.selectUsers().stream()
                .anyMatch(u -> user.getUserId().equals(u.getUserId())));

        assertEquals(1, UserDB.delete(fetched));
        assertFalse(UserDB.emailExists(user.getEmail()));
        assertNull(UserDB.getUserById(user.getUserId()));
        assertEquals(0, UserDB.update(fetched));
        assertEquals(0, UserDB.delete(fetched));
    }

    @Test
    void duplicateEmailRollsBackWithoutChangingExistingUser() {
        User user = new User("Alice", "Smith", "duplicate@example.com");
        UserDB.insert(user);
        User duplicate = new User("Bob", "Jones", user.getEmail());
        assertThrows(PersistenceException.class, () -> UserDB.insert(duplicate));
        assertEquals("Alice", UserDB.selectUser(user.getEmail()).getFirstName());
        assertEquals(1, UserDB.delete(user));
    }

    @Test
    void emailListAndSqlGatewaySeeEachOthersChanges() throws Exception {
        User user = new User("First", "User", "shared@example.com");
        UserDB.insert(user);
        try (var connection = ConnectionPool.getInstance().getConnection();
             var statement = connection.prepareStatement("UPDATE User SET FirstName = ? WHERE Email = ?")) {
            statement.setString(1, "Changed");
            statement.setString(2, user.getEmail());
            assertEquals(1, statement.executeUpdate());
        }
        assertEquals("Changed", UserDB.getUserById(user.getUserId()).getFirstName());
        assertEquals(1, UserDB.delete(user));
    }
}
