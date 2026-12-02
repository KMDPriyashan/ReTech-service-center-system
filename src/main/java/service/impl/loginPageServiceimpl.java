package service.impl;

import repository.loginPageRepository;
import service.loginPageService;

public class loginPageServiceimpl implements loginPageService {

    loginPageRepository loginPageRepository = new loginPageRepository();

    public boolean authentication(String username, String password){
        boolean loginCredintial = loginPageRepository.checkLoginCredintial(username, password);
        return loginCredintial;
    }
}
