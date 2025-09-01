package Basic3d_Render;

public class DisplayScreen {
    int width;
    int height;
    double Aspect= (double) width /height;

    public DisplayScreen()
    {
        this(45,80);
    }

    public DisplayScreen(int width, int height)
    {
        this.width=width;
        this.height=height;
    }


    public void draw(char[][] points)
    {
        for(int i=0;i<points.length;i++)
        {


        }

    }





}
