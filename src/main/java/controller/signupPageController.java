package controller;

import DTO.userDTO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import scene.SceneManager;
import service.impl.signupServiceimpl;
import service.signupService;
import util.AlertUtil;

public class signupPageController {

    @FXML public TextField txtFullName;
    @FXML public ComboBox<String> cmbRole;
    @FXML public TextField txtUsername;
    @FXML public TextField txtEmail;
    @FXML public PasswordField txtPassword;

    private final signupService service = new signupServiceimpl();

    @FXML
    public void initialize() {
        setupRoleComboBox();
    }

    private void setupRoleComboBox() {
        if (cmbRole != null) {
            cmbRole.setItems(FXCollections.observableArrayList(
                    "Admin",
                    "Technician",
                    "Receptionist"
            ));
            cmbRole.setValue("Technician");
        }
    }

    public void btnHandleClearOnAction(ActionEvent actionEvent) {
        txtUsername.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPassword.clear();

        if (cmbRole != null) {
            cmbRole.setValue("Technician");
        }

        txtFullName.requestFocus();
    }

    public void btnHandleSignUpOnAction(ActionEvent actionEvent) {
        String selectedRole = (cmbRole != null && cmbRole.getValue() != null)
                ? cmbRole.getValue().trim()
                : "";

        if (selectedRole.isEmpty()) {
            AlertUtil.showWarning("Validation", "Please select a user role.");
            return;
        }

        userDTO userDTO = new userDTO();
        userDTO.setUsername(txtUsername.getText() != null ? txtUsername.getText().trim() : "");
        userDTO.setRole(selectedRole);
        userDTO.setFullName(txtFullName.getText() != null ? txtFullName.getText().trim() : "");
        userDTO.setpassword(txtPassword.getText());
        userDTO.setActive(false);

        boolean signupedAuthentication = service.signupAuthentication(userDTO);
        if (signupedAuthentication) {
            AlertUtil.showConfirmation(
                    "Registration Successful",
                    "Account created successfully! Do you want to go to the Login page now?"
            );
            SceneManager.switchPage("/view/LoginView.fxml");
        } else {
            AlertUtil.showError("Registration Failed", "Could not create account. Please try again.");
        }
    }

    public void btnHandleBackToLoginOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/LoginView.fxml");
    }
}