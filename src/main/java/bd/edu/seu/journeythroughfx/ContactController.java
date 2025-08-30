package bd.edu.seu.journeythroughfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.RandomAccessFile;

public class ContactController {
    @FXML
    TextField contactFeild;
    @FXML
    TextField addressFeild;
    @FXML
    TextField mobileFeild;
    @FXML
    Label contactError;
    @FXML
    Label addressError;
    @FXML
    Label mobileError;
    @FXML
    Label saveMessage;

    @FXML
    void submitEvent(){
        String contact = contactFeild.getText();
        String address = addressFeild.getText();
        String mobile = mobileFeild.getText();
        String line = contact + "," + address + "," + mobile;

        if(contact == null || contact.isEmpty()){
            contactError.setText("*Contact is empty");
            return;
        }
        else{
            contactError.setText("");
        }

        if(address == null || address.isEmpty()){
            addressError.setText("*Address is empty");
            return;
        }
        else{
            addressError.setText("");
        }

        if(mobile == null || mobile.isEmpty()){
            mobileError.setText("*Mobile Number is empty");
            return;
        }
        else{
            mobileError.setText("");
        }

        if(mobile.length() != 11){
            mobileError.setText("11 Digits required");
            return;
        }
        else{
            mobileError.setText("");
        }

        if(!mobile.substring(0, 2).equals("01")){
            mobileError.setText("Should start with 01*********");
            return;
        }
        else{
            mobileError.setText("");
        }

        boolean mobileCheck = false;
        try{
            RandomAccessFile raf = new RandomAccessFile("contact.txt", "rw");
            String lines;
            while((lines = raf.readLine()) != null){
                String[] li = lines.split(",");
                //System.out.println(li[1] + " " + li[2]);
                if(li[2].equals(mobile)) {
                    mobileCheck = true;
                    mobileError.setText("This number already Exist");
                    return;
                }
            }
            if(!mobileCheck){
                raf.seek(raf.length());
                raf.writeBytes(line + "\n");
                saveMessage.setText("Contact added");
            }
            else{
                saveMessage.setText("");
            }
            raf.close();
        } catch (IOException ex){
            System.out.println("Error");
        }
    }

    public void logoutEvent(){
        HelloApplication.changeScene("login.fxml");
    }
}
