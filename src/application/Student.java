package application;

public class Student extends User implements Notification
{
    public Student(String name, String id)
    {
        super(name, id);
    }

    @Override
    public void sendNotification()
    {
        System.out.println("Order Ready!");
    }
    public void sendNotification(String message)
    {
        System.out.println(message);
    }
}
