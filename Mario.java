import greenfoot.*;

public class Mario extends Actor
{
    private int speed = 4;

    public Mario()
    {
        // Temporary Mario character
        GreenfootImage image = new GreenfootImage(30, 40);
        image.setColor(Color.RED);
        image.fillRect(0, 0, 30, 40);
        setImage(image);
    }

    public void act()
    {
        moveMario();
    }

    private void moveMario()
    {
        if (Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + speed, getY());
        }

        if (Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - speed, getY());
        }
    }
}