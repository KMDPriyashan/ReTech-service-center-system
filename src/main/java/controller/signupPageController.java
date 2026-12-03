package controller;

import DTO.userDTO;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import scene.SceneManager;
import service.impl.signupServiceimpl;
import service.signupService;

public class signupPageController {

    public TextField txtFullName;
    public ComboBox cmbRole;
    public TextField txtUsername;
    public TextField txtEmail;
    public PasswordField txtPassword;

    signupService service = new signupServiceimpl();


    public void btnHandleClearOnAction(ActionEvent actionEvent) {
        txtUsername.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPassword.clear();

        txtFullName.requestFocus();
    }

    public void btnHandleSignUpOnAction(ActionEvent actionEvent) {
        userDTO userDTO = new userDTO();

        userDTO.setUsername(txtUsername.getText());
        userDTO.setRole(cmbRole.getValue().toString());
        userDTO.setFullName(txtFullName.getText());
        userDTO.setpassword(txtPassword.getText());
        userDTO.setActive(false);

        service.signupAuthentication(userDTO);
    }

    public void btnHandleBackToLoginOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/LoginView.fxml");
    }
}
