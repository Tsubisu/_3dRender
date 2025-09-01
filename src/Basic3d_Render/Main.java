package Basic3d_Render;

import java.util.Arrays;
import java.util.Scanner;

@SuppressWarnings("DataFlowIssue")
public class Main {

    public static void main(String[] args)
    {
//        Camera_Specifications camera= new Camera_Specifications();
//        camera.SetFOv(60);
//        camera.SetCamera(0,0,0);
//        camera.SetLookDirection(0,1,0);
//        double[][] ClipSpace_Matrix=Matrix_Utility.Multiply(camera.GetProjectionMatrix(),camera.GetCameraMatrix());
//        Donut donut = new Donut();
//        donut.radius=2;
//        donut.torus=5;
//        donut.PosX=0;
//        donut.PosY=20;
//        donut.PosZ=0;
//
//        double x=0,y=0,z=0;
//        double[][] world= {{1,0,0,donut.PosX},{0,1,0,donut.PosY},{0,0,1,donut.PosZ},{0,0,0,1}}; //world space transformation matrix
//
//        donut.Generate();
//
//
//        double[][] DonutV=donut.GetDonutVertex();
//        double[][] DonutN=donut.GetDonutNormal();
//
//
//        Printer printer= new Printer();
//
//
//       for(;;)
//       {
//        double[][] PixelCoordinates= new double[11340][3];
//        double[][] NormalCoordinates= new double[11340][3];
//        int[] light_value= new int[11340];
//            double Cx=Math.cos(x),
//                   Cy=Math.cos(y),
//                   Cz=Math.cos(z),
//                   Sx=Math.sin(x),
//                   Sy=Math.sin(y),
//                   Sz=Math.sin(z);
//            double[][] RotationMatrix= {{Cz*Cy,Cz*Sy*Sx-Sz*Cx,Sz*Sx+Cz*Sy*Cx,0},{Sz*Cy,Cz*Cx+Sz*Sy*Sx,Sz*Sy*Cx-Cz*Sx,0},{-Sy,Cy*Sx,Cy*Cx,0},{0,0,0,1}};
//
//           for(int i=0;i<11340;i++)
//           {
//               double[][] tempV ={{DonutV[i][0]},{DonutV[i][1]},{DonutV[i][2]},{1}};
//               double[][] tempN ={{DonutN[i][0]},{DonutN[i][1]},{DonutN[i][2]},{1}};
//
//               double[][] RotatedVertex=Matrix_Utility.Multiply(world,RotationMatrix,tempV);
//               double[][] RotatedV=Matrix_Utility.Multiply(ClipSpace_Matrix,RotatedVertex);
//               double[][] RotatedN=Matrix_Utility.Multiply(RotationMatrix,tempN);
//
//               double w= RotatedV[3][0];
//               double Ndc_x= RotatedV[0][0]/w,
//                      Ndc_y=RotatedV[1][0]/w,
//                      Ndc_z=RotatedV[2][0]/w;
//
//
//               /* -1<Ndc_X<1
//                  -1<Ndc_Z<1
//                   0<Ndc_Y<1
//                  These are then mapped to the device view port. i.i. scale it to fit the screen size od the displayable window
//
//                 X(Viewport) = (Ndc_X+1)*Screen width/2     Maps -1 to 0 and 1 to Screen width
//                 Y(Viewport) =(Ndc_Z+1) *Screen height/2    Maps -1 to 0 and 1 to Screen height
//                 Z(Viewport)=(d_max-d_min)*Ndc_Y+d_min  i chose d max =0 and d min as 1 so Y(Viewport) = Ndc_Y
//                */
//
//               /* Now the vertex are in the coordinate system where x points to the right , y into the screen and z upwards
//                  But the screen is in a 2d screen with x pointing to the right and y pointing downwards z can be considered going into the screen
//                 ,so we have to convert the coordinate system
//
//                  And also in screen space the origin lies in the top left corner and the conversion of coordinate system only tells the position of the vertex
//                  with the basis of the new coordinate system.
//                  e.g. Before the vertex coordinate the height of the screen was the +(screen height) set by the size of the window
//                  After the conversion the height becomes -(screen height) so we need to remap it to 0 so we doo Y(viewport) after the conversion - screen height
//                                           */
//                if(Ndc_x<=1 && Ndc_x>=-1 && Ndc_y>=0 && Ndc_y<=1 && Ndc_z>=-1 && Ndc_z<=1)
//                {
//                    PixelCoordinates[i]= new double[]{(int)Math.round((Ndc_x+1)*144/2),(int)Math.round((-(Ndc_z+1)*81/2)+81),Ndc_y};
//                    light_value[i]=printer.normal(new double[]{0,-5,5},new double[]{RotatedVertex[0][0],RotatedVertex[1][0],RotatedVertex[2][0]},new double[]{RotatedN[0][0],RotatedN[1][0],RotatedN[2][0]});
//                }
//
//           }
//
//           printer.draw_array(PixelCoordinates,light_value);
//           x=x+.08;
//           y=y+0.06;
//           z=z+0.09;
//       }

        Scanner sc= new Scanner(System.in);
        String prompt="Enter the shape you want to generate \na) Donut b) Cube";
        String[] accepted_input={"Donut","Cube"};
        String input=Input_Checker.getSingleInput(String.class,sc,prompt,accepted_input);
        System.out.println(input);

    }
}



