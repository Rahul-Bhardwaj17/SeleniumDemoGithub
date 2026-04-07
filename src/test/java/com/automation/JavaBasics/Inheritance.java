package com.automation.JavaBasics;

class BaseTest { // Parent class //base class //super class

    public void setup() {
        System.out.println("Base setup");
    }
}

class LoginTest extends BaseTest {

    public void setup() {
        super.setup();
        System.out.println("Login setup");
    }

    public static void main(String[] args) {
        LoginTest obj = new LoginTest();
        obj.setup();

    }
}