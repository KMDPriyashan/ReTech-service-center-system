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

            Query<Long> query = session.createQuery(authenticationSql, Long.class);
            query.setParameter("username", username);
            query.setParameter("password", password);

            Long result = query.uniqueResult();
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


//package repository;
//
//import db.HibernateUtil;
//import org.hibernate.Session;
//import org.hibernate.query.Query;
//
//public class LoginPageRepository {
//
//    public boolean checkLoginCredential(String username, String password) {
//        if (username == null || password == null) {
//            return false;
//        }
//
//        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
//            // ඔයාට User Entity class එකක් තියෙනවා නම් (උදා: model.UserEntity):
//            // String hql = "SELECT u.id FROM UserEntity u WHERE u.username = :username AND u.password = :password";
//            // Query<Long> query = session.createQuery(hql, Long.class);
//
//            // Entity නැතුව direct table එකට Native SQL query එකක් ගහනවා නම්:
//            String sql = "SELECT COUNT(*) FROM users WHERE username = :username AND password = :password";
//            Query<Long> query = session.createNativeQuery(sql, Long.class);
//
//            query.setParameter("username", username);
//            query.setParameter("password", password);
//
//            Long count = query.uniqueResult();
//            return count != null && count > 0;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
