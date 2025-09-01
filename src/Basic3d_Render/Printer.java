package Basic3d_Render;

import java.util.Arrays;

public class Printer
{
    int screen_width=144;
    int screen_height=81;
    double[] Z_buffer=new double[11664];
    int[] Pixel = new int[11664];
    //for testing purpose let the light source be on the coordinates (20,-1,1). here the coordinates of light source is in screen space

    //draw_array returns the array of pixel co-ordinates to be printed
    public void draw_array(double[][] Vertex,int[] Light_value)
    {
        Arrays.fill(Z_buffer, 0, 11664, 1);
        Arrays.fill(Pixel, 0, 11664, 0);
        for (int i = 0; i < Vertex.length; i++)
        {
            int index = (int)((Vertex[i][0])+(Vertex[i][1])*screen_width);
            int N = Light_value[i];
            if (Vertex[i][0] <= 140 && Vertex[i][0] >= 0 && Vertex[i][1] <= 81 && Vertex[i][1] >= 0 && Z_buffer[index] >Vertex[i][2])
            {
                Z_buffer[index] = Vertex[i][2];
                Pixel[index] = new int[]{232,233,234,235,236,237,238,239,240,241,242,243,244,245,246,247,248,249,250,251,252,253,254,255}[Math.max(N, 0)];
            }

        }
        draw(Pixel);
    }


    public void draw(int[] c)
    {  System.out.print("\u001b[H");
        for (int k = 0; 11664 > k; k++)
            System.out.print(k % 144 > 0 ? "\033[38;5;"+c[k]+"m"+"+"+"\033[0m" : "\n");


    }

    public int normal(double[] L,double[] Vertex_position ,double[] Normal )
    {
        double mag =Math.sqrt(Math.pow((L[0]- Vertex_position[0]),2)+ Math.pow((L[1]- Vertex_position[1]),2)+Math.pow((L[2]- Vertex_position[2]),2));
        double[] Light_normal= {(L[0]- Vertex_position[0])/mag,(L[1]- Vertex_position[1])/mag,(L[2]- Vertex_position[2])/mag};

        return (int) Math.max(0,Math.min(Math.round(23*(Normal[0]*Light_normal[0]+Normal[1]*Light_normal[1]+Light_normal[2]*Normal[2])),23));
    }

}
