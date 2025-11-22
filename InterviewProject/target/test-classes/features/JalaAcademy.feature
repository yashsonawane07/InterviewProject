@JalaAcademy_Sanity
Feature: Verify Jala Academy Page

Background: Login to Jala Academy website
 Given User launch "https://magnus.jalatechnologies.com/Account/Login" site
 When User enters "training@jalaacademy.com" as username
 And User enters "jobprogram" as password 
 And User clicks on "lblSignIn" button
 Then User should launch on home page of Jala Academy web site


  Scenario: Verify Creat New Employee feature
    Given User Clicks on "lbl" on Jala Academy home page
   


