/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Project_Final;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class SignUpController implements Initializable {

    @FXML
    private Label labelTitle;
    @FXML
    private Label labelUsername;
    @FXML
    private Label labelPassword;
    @FXML
    private Label labelConfirmPassword;
    @FXML
    private Label labelError;
    @FXML
    private PasswordField passwordfieldPassword;
    @FXML
    private PasswordField passwordfieldConfirmPassword;
    @FXML
    private Button buttonCreate;
    @FXML
    private Button buttonClear;
    @FXML
    private TextField textfieldUsername;
    @FXML
    private Label labelAnotation;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleCreate(ActionEvent event) {
        if(!textfieldUsername.getText().contains("@")){
            labelAnotation.setText("\" @ \"!");
        }else if(!passwordfieldPassword.getText().equals(passwordfieldConfirmPassword.getText())){
            labelError.setText("Passwords are not matched");
            labelAnotation.setText("");
            
        }else{
            
            labelError.setText("There we Go!");
            labelAnotation.setText("");
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        textfieldUsername.clear();
        passwordfieldPassword.clear();
        passwordfieldConfirmPassword.clear();
        labelAnotation.setText("");
        labelError.setText(" ");
    }
    
}
