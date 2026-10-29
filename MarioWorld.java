import greenfoot.*;

public class MarioWorld extends World
{
    public MarioWorld()
    {
        super(800, 500, 1);

        // Sky blue background
        GreenfootImage background = getBackground();
        background.setColor(new Color(135, 206, 235));
        background.fill();

        // Create Mario
        addObject(new Mario(), 100, 350);
    }
}