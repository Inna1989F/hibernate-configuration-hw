package mate.academy.utill;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sessionFactory =
            initSessionFactory();

    private HibernateUtil() {
    }

    private static SessionFactory initSessionFactory() {
        Configuration configuration = new Configuration()
                .configure();

        String url = configuration.getProperty(
                "hibernate.connection.url");

        if (url != null && url.startsWith("jdbc:mysql:")) {
            String password = System.getenv("YOUR_PASSWORD");

            if (password == null) {
                throw new IllegalStateException(
                        "YOUR_PASSWORD is not set");
            }

            configuration.setProperty(
                    "hibernate.connection.password", password);
        }
        return configuration.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
