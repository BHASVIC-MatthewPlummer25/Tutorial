import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Button here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Button extends Actor
{
    /**
     * Act - do whatever the Button wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    Color colour;
    MyWorld world;
    public Button(Color colour, MyWorld world)
    {
        this.colour = colour;
        this.world = world;
        getImage().setColor(colour);
        getImage().scale(20, 50);
        getImage().fillRect(0, 0, 10, 50);
    }
    public void act()
    {
        // Add your action code here.
        if (Greenfoot.mouseClicked(this))
        {
            world.colour = colour;
        }
    }
}
