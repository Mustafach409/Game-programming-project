import greenfoot.*;
public class StartWorld extends World
{
    public StartWorld()
    {
        super(600, 400, 1);

        GreenfootImage bg = getBackground();
        bg.setColor(Color.BLACK);
        bg.fill();

        showText("CATCHFALL", 300, 130);
        showText("Created by Joel and Mustafa", 300, 200);
        showText("Click anywhere to start", 300, 300);
    }

    public void act()
    {
        if (Greenfoot.mouseClicked(null) || Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
