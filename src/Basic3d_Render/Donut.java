package Basic3d_Render;

//The axes for model space are X-axis points towards right
//Y-axis points into the screen
//Z-axis points upwards

public class Donut implements Shape {
    public double radius,torus;
    public double PosX,PosY,PosZ;
    private double[][] Dx= new double[11340][3];
    private double[][] Dn= new double[11340][3];

    public Donut(int radius,int torus)
    {
        this(radius, torus, '.' );
    }

    public Donut()
    {
       this(4,3,'.');
    }

    public Donut(int radius,int torus, char c)
    {
        this.torus=torus;
        this.radius=radius;
    }


    public double[][] GetDonutVertex()
    {
        return Dx;
    }

    public double[][] GetDonutNormal()
    {
        return Dn;
    }


    public void Generate()
    //Generate a circle of radius r about d units from origin in XY plane
    //Rotate the said circle about yaxis
    {
        double r = radius,
                d = torus;

        double[][] DonutV = new double[11340][3];
        double[][] DonutN = new double[11340][3];
        int index = 0;
        //First j loop generates a circle for each cross-section of the donut
        //Then i loop iterates and rotates it about y-axis to generate the donut

        for (double i = 0; i < 6.28; i += 0.05)
            for (double j = 0; j < 6.28; j += 0.07)
            {
                double cj = Math.cos(j),
                        sj = Math.sin(j),
                        ci = Math.cos(i),
                        si = Math.sin(i);

                double x = ci * (d + cj * r),
                        y = sj * r,
                        z = -si * (cj * r + d);

                double xn = ci * cj,
                        yn = sj,
                        zn = -si * cj;


                if (x == 0) {
                    x += 0;
                }

                if (y == 0) {
                    y += 0;
                }
                if (z == 0) {
                    z += 0;
                }
                DonutV[index][0] = x;
                DonutV[index][1] = y;
                DonutV[index][2] = z;
                DonutN[index][0] = xn;
                DonutN[index][1] = yn;
                DonutN[index][2] = zn;

                index++;
            }
        Dx=DonutV;
        Dn=DonutN;
    }
}