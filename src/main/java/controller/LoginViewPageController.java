package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import scene.SceneManager;
import service.impl.loginPageServiceimpl;
import service.loginPageService;

public class LoginViewPageController {
    public PasswordField txtPassword;
    public TextField txtUsername;
    public Button btnClear;
    public Button btnLogin;

    loginPageService service = new loginPageServiceimpl();

    public void btnClearHandle(ActionEvent actionEvent) {

    }

    public void btnHandleLogin(ActionEvent actionEvent) {
        boolean authentication = service.authentication(txtUsername.getText(), txtPassword.getText());
        if (authentication){
            SceneManager.switchPage("/view/SignupView.fxml");
        }
    }
}
