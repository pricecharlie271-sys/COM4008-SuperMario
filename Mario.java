import greenfoot.*;

public class Mario extends Actor
{
    private int speed = 4;
    private int verticalSpeed = 0;
    private int gravity = 1;
    private int jumpStrength = -14;

    private boolean onGround = false;

    public Mario()
    {
        GreenfootImage image =
            new GreenfootImage(30, 40);

        image.setColor(Color.RED);
        image.fill();

        setImage(image);
    }

    public void act()
    {
        moveMario();
        jump();
        applyGravity();
    }

    private void moveMario()
    {
        int newX = getX();

        if (Greenfoot.isKeyDown("right"))
        {
            newX += speed;
        }

        if (Greenfoot.isKeyDown("left"))
        {
            newX -= speed;
        }

        // Keep Mario inside the screen
        newX = Math.max(15, Math.min(785, newX));

        setLocation(newX, getY());
    }

    private void jump()
    {
        if (Greenfoot.isKeyDown("space") && onGround)
        {
            verticalSpeed = jumpStrength;
            onGround = false;
        }
    }

    private void applyGravity()
    {
        verticalSpeed += gravity;

        int newY = getY() + verticalSpeed;

        // Mario's centre when standing on the floor
        int floorPosition = MarioWorld.GROUND_Y - 20;

        if (newY >= floorPosition)
        {
            newY = floorPosition;
            verticalSpeed = 0;
            onGround = true;
        }
        else
        {
            onGround = false;
        }

        setLocation(getX(), Math.max(20, newY));
    }
}