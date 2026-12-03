package repository;

import db.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import scene.SceneManager;

import java.sql.PreparedStatement;

public class loginPageRepository {
    public boolean checkLoginCredintial(String username, String password){

        if (username == null || password == null){
            return false;
        }
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            String authenticationSql = "SELECT u.id FROM UserEntity u WHERE u.username = :username AND u.password = :password";

            Query<Integer> query = session.createQuery(authenticationSql, Integer.class);
            query.setParameter("username", username);
            query.setParameter("password", password);

            Integer result = query.uniqueResult();
            if (result <= 0){
                return false;
            }
            return true;


        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}