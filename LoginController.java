/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Project_Final;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

/**
 * FXML Controller class
 *
 * @author nedal
 */
public class LoginController implements Initializable {

    @FXML
    private GridPane gridPane;
    @FXML
    private Label labelTitle;
    @FXML
    private Label labelUsername;
    @FXML
    private Label labelPassword;
    @FXML
    private Label labelError;
    @FXML
    private Button buttonLogin;
    @FXML
    private Button buttonClear;
    @FXML
    private Label labelNewAccount;
    @FXML
    private Button buttonSignup;
    @FXML
    private PasswordField passwordfieldPassword;
    @FXML
    private TextField textfieldUsername;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleButtonLogin(ActionEvent event) {
         try {
            Scanner in = new Scanner(new File("./src/Project_Final/users.txt"));
            while (in.hasNextLine()) {
                if (textfieldUsername.getText().equals(in.next()) &&
                    toMD5(passwordfieldPassword.getText()).equals(in.next())) {
                    labelError.setText("Valid User");
                     labelError.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                    break;
                } else {
                    labelError.setText("Invalid username or password");
                    labelError.setStyle("-fx-text-fill:red;");
                    labelError.setStyle(labelError.getStyle()+"-fx-font-weight:bold;");
                    
                }
            }
            in.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (NoSuchAlgorithmException ex) {
            ex.printStackTrace();
        }
        
    }
    
    public String toMD5(String text) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes());
        byte[] digest = md.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }


    @FXML
    private void handleButtonClear(ActionEvent event) {
         textfieldUsername.clear();
        passwordfieldPassword.clear();
        labelError.setText(" ");
        
    }

    @FXML
    private void handleSignUp(ActionEvent event) {
        textfieldUsername.clear();
        passwordfieldPassword.clear();
        labelError.setText("");
    }
    
}
