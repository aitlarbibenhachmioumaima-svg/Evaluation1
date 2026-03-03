package ma.projet;

import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class App {

    public static void main(String[] args) {

        try {
            // Appel SessionFactory
            SessionFactory sf = HibernateUtil.getSessionFactory();

            // Ouvrir session
            Session session = sf.openSession();

            System.out.println("Connexion réussie à la base de données ");

            session.close();
            sf.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}