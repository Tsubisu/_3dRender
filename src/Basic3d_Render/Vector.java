package Basic3d_Render;

public class Vector {
    private double[][] vect;

//    public Vector(double[][] k)
//    {
//      if(!Matrix_Utility.Dimension_checker(k,1))
//        this.vect=
//
//
//
//    }




    public static double Dot_product(double[][] a ,double[][] b)
    {
        double D=0;
            int R1=Matrix_Utility.Dimension_checker(a,0);
           int R2=Matrix_Utility.Dimension_checker(b,0);
           int C1=Matrix_Utility.Dimension_checker(a,1);
           int C2=Matrix_Utility.Dimension_checker(b,1);
           if(R1==R2 && C1==1 && C2==1){
               for(int i=0;i<a.length;i++)
               {
                   D+=a[i][0]*b[i][0];
               }
           }
           else
               throw new IllegalArgumentException("The 2d matrix must have column length of 1 and the length of the row must be equal ");
           return D;
        }
    }
