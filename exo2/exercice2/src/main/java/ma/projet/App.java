package ma.projet;

import  ma.projet.util.HibernateUtil;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {

        HibernateUtil.getSessionFactory().openSession();
    }
}
