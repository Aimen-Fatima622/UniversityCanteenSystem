package application;

public class User
{
    protected String name;
    protected String id;

    public User()
    {
        this.name = "";
        this.id = "";
    }

    public User(String name, String id)
    {
        this.name = name;
        this.id = id;
    }
}