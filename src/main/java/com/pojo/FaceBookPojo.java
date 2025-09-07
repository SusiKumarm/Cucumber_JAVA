package com.pojo;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.LibGloabal;



	public class FaceBookPojo extends LibGloabal {

	    // Constructor -> initialize elements
	    public FaceBookPojo() {
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "email")
	    private WebElement txtUser;

	    @FindBy(id = "pass")
	    private WebElement txtPass;

	    @FindBy(name = "login")
	    private WebElement btnLogIn;

	    // Getters
	    public WebElement getTxtUser() {
	        return txtUser;
	    }

	    public WebElement getTxtPass() {
	        return txtPass;
	    }

	    public WebElement getBtnLogIn() {
	        return btnLogIn;
	    }
	
	
	
	
}
