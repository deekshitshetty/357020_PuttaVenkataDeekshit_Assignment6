package org.example;

public class account
{
    private int id;
    private String name;
    private double balance;

    public account()
    {
    }

    //constructor
    public account(int id, String name, double balance)
    {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public account(String name, double balance)
    {
        this.name = name;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString()
    {
        return "account{id=" + id + ", name='" + name + "', balance=" + balance + '}';
    }
}
