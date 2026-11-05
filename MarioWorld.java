import greenfoot.*;

public class MarioWorld extends World
{
    // Background Music
    private GreenfootSound backgroundMusic =
        new GreenfootSound("background.mp3");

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

        // Sky Background Color
        background.setColor(new Color(146, 144, 255));
        background.fill();

        // Load the Mario ground texture
        GreenfootImage ground =
            new GreenfootImage("ground.png");

        ground.scale(32, 32);

        // Ground Texture
        for (int x = 0; x < 800; x += 32)
        {
            for (int y = GROUND_Y; y < 500; y += 32)
            {
                background.drawImage(ground, x, y);
            }
        }
    }

    // Start background music when game runs
    @Override
    public void started()
    {
        backgroundMusic.setVolume(50);
        backgroundMusic.playLoop();
    }

    // Stop background music when paused
    @Override
    public void stopped()
    {
        backgroundMusic.pause();
    }
}