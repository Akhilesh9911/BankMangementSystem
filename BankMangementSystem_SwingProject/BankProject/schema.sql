CREATE DATABASE IF NOT EXISTS bankmangementsystem;
USE bankmangementsystem;

CREATE TABLE IF NOT EXISTS signup (
    formno      VARCHAR(20) PRIMARY KEY,
    name        VARCHAR(100),
    fname       VARCHAR(100),
    dob         VARCHAR(20),
    gender      VARCHAR(10),
    email       VARCHAR(100),
    marital     VARCHAR(20),
    address     VARCHAR(200),
    city        VARCHAR(50),
    state       VARCHAR(50),
    pincode     VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS signuptwo (
    formno          VARCHAR(20) PRIMARY KEY,
    religion        VARCHAR(30),
    category        VARCHAR(20),
    income          VARCHAR(50),
    education       VARCHAR(50),
    occupation      VARCHAR(50),
    pan             VARCHAR(20),
    aadhar          VARCHAR(20),
    seniorcitizen   VARCHAR(5),
    existingaccount VARCHAR(5)
);

CREATE TABLE IF NOT EXISTS signupthree (
    formno      VARCHAR(20) PRIMARY KEY,
    accounttype VARCHAR(50),
    cardnumber  VARCHAR(20),
    pin         VARCHAR(10),
    facility    VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS login (
    formno      VARCHAR(20),
    cardnumber  VARCHAR(20),
    pin         VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS bank (
    pin     VARCHAR(10),
    date    DATETIME,
    type    VARCHAR(20),
    amount  INT
);
