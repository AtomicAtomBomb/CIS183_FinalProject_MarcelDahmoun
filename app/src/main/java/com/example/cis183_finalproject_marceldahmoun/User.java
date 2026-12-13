package com.example.cis183_finalproject_marceldahmoun;

public class User
{
    private String fname;
    private String lname;
    private String password;
    private String email;

    public User()
    {

    }

    public User(String f, String l, String p, String e)
    {
        fname = f;
        lname = l;
        password = p;
        email = e;
    }

    //Getters/Setters

    public String getFname()
    {
        return fname;
    }

    public void setFname(String fname)
    {
        this.fname = fname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String lname)
    {
        this.lname = lname;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }
}
