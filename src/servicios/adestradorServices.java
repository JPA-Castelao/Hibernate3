package servicios;

import config.HibernateConfig;
import entidades.adestrador;
import entidades.pokedex;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Date;

public class adestradorServices {

    public void insertarEntrada(String nome, Date nacemento) {

        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {
            Transaction tx = ses.beginTransaction();

            System.out.println("INSERTANDO ADESTRADOR");
            adestrador ad = new adestrador(nome, nacemento);
            ses.save(ad);
            tx.commit();


        } catch (Exception e) {
            System.err.println("ERROR TIPO: " + e.getMessage());
        }


    }

}
