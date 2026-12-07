package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import scene.SceneManager;
import service.impl.loginPageServiceimpl;
import service.loginPageService;
import util.AlertUtil;

public class LoginViewPageController {
    public PasswordField txtPassword;
    public TextField txtUsername;
    public Button btnClear;
    public Button btnLogin;

    loginPageService service = new loginPageServiceimpl();

    public void btnClearHandleOnAction(ActionEvent actionEvent) {
        txtUsername.clear();
        txtPassword.clear();
        txtUsername.requestFocus();

    }

    public void btnHandleLoginOnAction(ActionEvent actionEvent) {
        boolean authentication = service.loginAuthentication(txtUsername.getText(), txtPassword.getText());
        if (authentication){
            AlertUtil.showInfo("Login Successful", "Welcome back, " + txtUsername.getText() + "!");
            SceneManager.switchPage("/view/dashboard.fxml");
        }
    }
}
