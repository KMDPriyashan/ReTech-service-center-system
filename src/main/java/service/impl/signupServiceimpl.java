package service.impl;

import DTO.userDTO;
import repository.signupRepository;
import service.signupService;

public class signupServiceimpl implements signupService {

    signupRepository repository = new signupRepository();

    @Override
    public boolean signupAuthentication(userDTO userDTO) {
        repository.savedUserDetails(userDTO);
        return true;
    }
}
