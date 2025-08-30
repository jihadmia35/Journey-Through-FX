package bd.edu.seu.journeythroughfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.RandomAccessFile;

public class LoginController {
    @FXML
    TextField emailFeild;
    @FXML
    PasswordField passFeild;
    @FXML
    Label emailError;
    @FXML
    Label passError;
    @FXML
    Label loginError;

    @FXML
    void loginEvent(){
        String email = emailFeild.getText();
        String pass = passFeild.getText();

        if(email == null || email.isEmpty()){
            emailError.setText("*Email is empty");
            return;
        }
        else{
            emailError.setText("");
        }

        if(pass == null || pass.isEmpty()){
            passError.setText("*Password is empty");
            return;
        }
        else{
            passError.setText("");
        }

        boolean longInSuccess = false;
        try{
            RandomAccessFile raf = new RandomAccessFile("register.txt", "r");
            String lines;
            while((lines = raf.readLine()) != null){
                String[] li = lines.split(",");
                //System.out.println(li[1] + " " + li[2]);
                if(li[1].equals(email) && li[2].equals(pass)){
                    longInSuccess = true;
                    break;
                }
            }
            raf.close();
        } catch (IOException ex){
            System.out.println("Error");
        }

        if(longInSuccess){
            loginError.setText("User logged in");
            HelloApplication.changeScene("contact.fxml");
        }
        else{
            loginError.setText("");
            loginError.setText("User not found");
            return;
        }
    }



    @FXML
    public void changeToRegister(){
        HelloApplication.changeScene("register.fxml");
    }
}
