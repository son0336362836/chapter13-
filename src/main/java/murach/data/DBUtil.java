package murach.data;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DBUtil implements ServletContextListener {

    private static EntityManagerFactory emf;

    public static synchronized EntityManagerFactory getEmFactory() {
        if (emf == null || !emf.isOpen()) {
            emf = Persistence.createEntityManagerFactory("emailListPU",
                    ConnectionPool.getInstance().jpaProperties());
        }
        return emf;
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        closeEmFactory();
        // Leave drivers owned by Tomcat's shared JNDI pool registered.
        for (Driver driver : DriverManager.drivers().toList()) {
            if (driver.getClass().getClassLoader() != DBUtil.class.getClassLoader()) {
                continue;
            }
            if (driver instanceof com.mysql.cj.jdbc.Driver) {
                com.mysql.cj.jdbc.AbandonedConnectionCleanupThread.checkedShutdown();
            }
            try {
                DriverManager.deregisterDriver(driver);
            } catch (SQLException e) {
                event.getServletContext().log("Could not deregister JDBC driver", e);
            }
        }
    }

    public static synchronized void closeEmFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    public static void closeStatement(Statement s) {
        try {
            if (s != null) {
                s.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void closeResultSet(ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
