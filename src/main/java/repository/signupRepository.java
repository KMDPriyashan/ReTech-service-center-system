package repository;

import DTO.userDTO;
import db.HibernateUtil;
import entity.UserEntity;

public class signupRepository {

    public boolean savedUserDetails(userDTO userDTO){

        UserEntity entity = new UserEntity();

        entity.setUserId(userDTO.getUserId());
        entity.setUsername(userDTO.getUsername());
        entity.setFullName(userDTO.getFullName());
        entity.setpassword(userDTO.getpassword());
        entity.setRole(userDTO.getRole());
        entity.setActive(userDTO.isActive());

        HibernateUtil.executeInTransaction(session -> session.persist(entity));
        return true;
    }
}
