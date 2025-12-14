package com.example.test;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class SampleController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button autSigInButton;

    @FXML
    private TextField loginField;

    @FXML
    private Button loginSignUpButton;

    @FXML
    private PasswordField passwordField;

    @FXML
    void initialize() {
    	autSigInButton.setOnAction(event->{
    		String loginText=loginField.getText().trim();
    		String loginPassword=passwordField.getText().trim();
    		if(!loginText.equals("") && !loginPassword.equals("")) 
    			loginUser(loginText,loginPassword);
    			else 
					System.out.println("Login and Password is empty");
			   		
    	});
    	
    	loginSignUpButton.setOnAction(event ->{
    		System.out.println("Вы нажали  на кнопку Зарегистрироваться");
    		System.out.println(loginSignUpButton.getScene());
    		//получаем по кнопке декарации, окно прячем его
    		loginSignUpButton.getScene().getWindow().hide();
    		//создаём переменную типа loader
    		FXMLLoader loader=new FXMLLoader();
    		//setLocation позволяет указать место нужного нам файла
    		loader.setLocation(getClass().getResource("/application/signUp.fxml"));
    		try {
    			//загружаем файл
    			loader.load();
    		}catch (IOException e) {
    			e.printStackTrace();
    		}
    		Parent root=loader.getRoot();
    		Stage stage=new Stage();
    		stage.setScene(new Scene(root));
    		stage.showAndWait();
    	});
    
    }

	private void loginUser(String loginText,String loginPassword) {
    	//выделяем память под dbHandler
    	DatabaseHandler dbHandler=new DatabaseHandler();
    	User user=new User();
    	user.setUserName(loginText);
    	user.setPassword(loginPassword);
    	ResultSet resultSet=dbHandler.getUser(user);
    	int counter=0;
    	try {
    	while(resultSet.next()) {
    		counter++;
    	}
    	}catch(SQLException e){
    		e.printStackTrace();
    	}
    	 	if(counter >=1) {
    		System.out.println("Success!");
    	}
    }

}

