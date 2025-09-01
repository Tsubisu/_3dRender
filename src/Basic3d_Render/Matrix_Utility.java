package Basic3d_Render;

// Define a matrix with double[][]
//To define a vector use double[0][n] : where n is the length of vector
// The vector defined will be row vector to get a column vector use {} in between each double
public class Matrix_Utility
{

    public static double[][] sum(double[][]... Arrays){
        double[][] k=Arrays[0];
        //int[][] k=new int[row.length][row[0].length];
    for(int i=1;i<Arrays.length;i++)
    {
        int M1R=Dimension_checker(Arrays[i-1],0), //0 for row check and 1 for column check
            M1C=Dimension_checker(Arrays[i-1],1),
            M2R=Dimension_checker(Arrays[i],0),
            M2C=Dimension_checker(Arrays[i],1);
        if( M2C == -1 || M1R != M2R || M1C != M2C){
            System.out.println("The Matrix Sizes are not equal");
            return null;

        }
        else
        {
              k= Matrix_Utility.Matrix_addition(k,Arrays[i]);
        }
    }
        return k;
    }

    public static double[][] Multiply(double[][]... Matrix)
    {

        //double[][] product= new double[a.length][b[0].length];
        for(int i=1;i<Matrix.length;i++){
            double[][] a=Matrix[0];
            double[][] b= Matrix[i];
            double[][] product= new double[a.length][b[0].length];
            int ac= Matrix_Utility.Dimension_checker(a,1);
            int ar= Matrix_Utility.Dimension_checker(a,0);
            int bc= Matrix_Utility.Dimension_checker(b,1);
            int br= Matrix_Utility.Dimension_checker(b,0);

            if(ar == -1 || bc == -1 || br == -1 || ac != br)
            {
                System.out.println("\nThe condition for matrix multiplication is not met at method Matrix_Utility.Multiply)");
                return null;
            }
            else{
                product=Matrix_Utility.Matrix_Multiplier(Matrix[0],Matrix[i]);
                Matrix[0]=product;
            }
        }
        return Matrix[0];
    }

    private static double[][] Matrix_addition(double[][] a,double[][] b){
        double[][] count= new double[a.length][a[0].length];
        for(int i=0;i<count.length;i++)
        {
            for(int j=0;j<count[0].length;j++)
        {
            count[i][j]=a[i][j]+b[i][j];
        }
        }

        return count;

    }
    public static void Matrix_printer(double[][] Matrix)
    {
        for (double[] matrix : Matrix) {
            System.out.print("\n | ");
            for (int j = 0; j < Matrix[0].length; j++) {
                System.out.print(matrix[j] + " ");
            }
            System.out.print("|");
        }
        System.out.println();
    }


    public static int Dimension_checker(double[][] check,int value) {  //0 for row check and 1 for column check
       int Dimension=0;
       int length = check.length;

        switch(value){
            case(1):
                if(length==1)
                {
                    Dimension=check[0].length;
                }
                else
                {
                    for(int i=1;i<length;i++)
                    {
                        if (check[i-1].length==check[i].length) {
                        Dimension=check[i-1].length;
                    }
                        else
                        {
                        Dimension=-1;
                        break;
                        }
                    }
                }
                break;

        case(0):
                Dimension=check.length;

                break;

        }
        return Dimension;
    }

    private static double[][] Matrix_Multiplier(double[][]a, double[][] b ) //for Matrix a x Matrix b
    {

        double[][] Multiple= new double[a.length][b[0].length];
        for(int i=0;i<a.length;i++ )
        {
            for(int j=0;j<b[0].length;j++)
            {

                for (int k = 0; k < a[i].length; k++)
                {
                    Multiple[i][j] =Multiple[i][j]+ (a[i][k]) * (b[k][j]);

                }
            }
        }
        return Multiple;
    }
    public static double[][] Transpose(double[][] a)
    {
        double[][] t= new double[a[0].length][a.length];
        for(int i=0;i<a[0].length;i++)
            for(int j=0;j<a.length;j++)
            {
                t[i][j]=a[j][i];

            }
        return t;
    }
    public static double[][] Matrix_Multiplier2(double[][]a, double[][] b ) //for Matrix a x Matrix b
    {
        double[][] k=Matrix_Utility.Transpose(b);

        double[][] Multiple= new double[a.length][b[0].length];
        for(int i=0;i<a.length;i++ )
        {
            for(int j=0;j<k.length;j++)
            {
              //  Multiple[i][j]+=Vector.Dot_product(a[i][],k[][])

            }
        }
        return Multiple;
    }

//    public static double[][] Normalize(double[][] Position1,double[][] Position2)
//    {
//
//    }
}
