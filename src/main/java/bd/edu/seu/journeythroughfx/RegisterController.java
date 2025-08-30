package bd.edu.seu.journeythroughfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RegisterController {
    @FXML
    TextField nameFeild;
    @FXML
    TextField emaiFeild;
    @FXML
    PasswordField passFeild;
    @FXML
    PasswordField confirmPassFeild;
    @FXML
    Label samePassError;
    @FXML
    Label nameError;
    @FXML
    Label emailError;
    @FXML
    Label passError;
    @FXML
    Label confirmPassError;



    @FXML
    void registerEvent(){
        String name = nameFeild.getText();
        String email =emaiFeild.getText();
        String pass = passFeild.getText();
        String confirmPass = confirmPassFeild.getText();
        String line = name + "," + email + "," + pass + "," + confirmPass;

        if(name == null || name.isEmpty()){
            nameError.setText("*Name is empty");
            return;
        }
        else{
            nameError.setText("");
        }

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

        if(confirmPass == null || confirmPass.isEmpty()){
            confirmPassError.setText("*Confirm Password is empty");
            return;
        }
        else{
            confirmPassError.setText("");
        }

        if(!pass.equals(confirmPass)){
            samePassError.setText("*passwords are not same");
            return;
        }
        else{
            samePassError.setText("");
        }

        try{
            RandomAccessFile raf = new RandomAccessFile("register.txt", "rw");
            String lines;
            while((lines = raf.readLine()) != null){
                String[] li = lines.split(",");
                if(li[1].equals(email)){
                    emailError.setText("This Email already Exist");
                    return;
                }
            }
            raf.seek(raf.length());
            raf.writeBytes(line + "\n");
            raf.close();
        } catch (IOException ex){
            System.out.println("Error");
        }

        HelloApplication.changeScene("login.fxml");
    }

}
