import greenfoot.*;

public class Mario extends Actor
{
    private int speed = 4;
    private int verticalSpeed = 0;
    private int gravity = 1;
    private int jumpStrength = -14;

    private boolean onGround = false;
    private boolean facingRight = true;

    private GreenfootImage idle;
    private GreenfootImage walk1;
    private GreenfootImage walk2;
    private GreenfootImage jump;

    private int animationTimer = 0;

    public Mario()
    {
        idle = loadSprite("mario_idle.png");
        walk1 = loadSprite("mario_walk1.png");
        walk2 = loadSprite("mario_walk2.png");
        jump = loadSprite("mario_jump.png");

        setImage(idle);
    }

    private GreenfootImage loadSprite(String filename)
    {
        GreenfootImage sprite = new GreenfootImage(filename);
        sprite.scale(40, 40);
        return sprite;
    }

    public void act()
    {
        moveMario();
        jump();
        applyGravity();
        animateMario();
    }

    private void moveMario()
    {
        int newX = getX();

        if (Greenfoot.isKeyDown("right"))
        {
            newX += speed;
            facingRight = true;
        }

        if (Greenfoot.isKeyDown("left"))
        {
            newX -= speed;
            facingRight = false;
        }

        newX = Math.max(15, Math.min(785, newX));
        setLocation(newX, getY());
    }

    private void jump()
    {
        if (Greenfoot.isKeyDown("up") && onGround)
        {
            verticalSpeed = jumpStrength;
            onGround = false;
        }
    }

    private void applyGravity()
    {
        verticalSpeed += gravity;

        int newY = getY() + verticalSpeed;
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

private void animateMario()
{
    GreenfootImage sprite;

    boolean moving =
        Greenfoot.isKeyDown("left") ||
        Greenfoot.isKeyDown("right");

    // Jumping and falling

    if (!onGround)
    {
        sprite = jump;
    }
    // Walking

    else if (moving)
    {
        animationTimer++;

        if ((animationTimer / 8) % 2 == 0)
        {
            sprite = walk1;
        }
        else
        {
            sprite = walk2;
        }
    }
    // Idle

    else
    {
        animationTimer = 0;
        sprite = idle;
    }

    GreenfootImage display = new GreenfootImage(sprite);

    if (!facingRight)
    {
        display.mirrorHorizontally();
    }

    setImage(display);

}}
