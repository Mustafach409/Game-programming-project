import greenfoot.*;

public class SplashWorld extends World
{
    private long startTime;

    public SplashWorld()
    {
        super(600, 400, 1);

        startTime = System.currentTimeMillis();

        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.fill();

        // Vanier logo
        GreenfootImage logo = new GreenfootImage("vanier_logo.png");
        logo.scale(300, 100);
        getBackground().drawImage(logo, 150, 50);

        showText("GAME PROGRAMMING 1", 300, 220);
        showText("Team Members: Joel and Mustafa", 300, 270);
    }

    public void act()
    {
        if (System.currentTimeMillis() - startTime >= 3000)
        {
            Greenfoot.setWorld(new StartWorld());
        }
    }
}