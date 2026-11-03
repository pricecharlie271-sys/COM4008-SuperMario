
import greenfoot.*;

public class MarioWorld extends World
{
    public static final int GROUND_Y = 420;

    public MarioWorld()
    {
        super(800, 500, 1);

        createBackground();
        addObject(new Mario(), 100, GROUND_Y - 20);
    }

    private void createBackground()
    {
        GreenfootImage background = getBackground();

        // Blue sky
        background.setColor(new Color(135, 206, 235));
        background.fill();

        // Load the Mario ground texture
        GreenfootImage ground =
            new GreenfootImage("ground.png");

        ground.scale(32, 32);

        // Repeat ground tiles across the level
        for (int x = 0; x < 800; x += 32)
        {
            for (int y = GROUND_Y; y < 500; y += 32)
            {
                background.drawImage(ground, x, y);
            }
        }
    }
}
