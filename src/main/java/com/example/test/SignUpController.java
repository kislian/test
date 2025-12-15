package com.example.test;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SignUpController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signUpButton;

    @FXML
    private CheckBox signUpCheckBoxMan;

    @FXML
    private TextField signUpCountry;

    @FXML
    private TextField signUpLastName;

    @FXML
    private TextField signUpName;

    @FXML
    private CheckBox signUpWomen;

	@FXML
	//событие на нажатие кнопки <<Зарегистрироваться>>
	void initialize() {
		signUpButton.setOnAction(event -> {
			signUpNewUser();
		});
	}

	private void signUpNewUser() {
		DatabaseHandler dbHandler = new DatabaseHandler();
//считываем значения полей формы
		String firstName = signUpName.getText();
		String lastName = signUpLastName.getText();
		String userName = loginField.getText();
		String password = passwordField.getText();
		String location = signUpCountry.getText();
		//пока не дописана
		String gender = "";
		//передаём параметры методу signUpUser класса DatabaseHandle  переменную dbHandler типа DatabaseHandler
		dbHandler.signUpUser(new User(firstName, lastName, userName, password, location, gender));
	}

}

