package Basic3d_Render;

public class Camera_Specifications {
   private double CameraPosX=0,CameraPosY=0,CameraPosZ=0;
    private double LookX=0,LookY=1,LookZ=0;
    private double[][] CameraMatrix=new double[4][4];
    private double[][] ProjectionMatrix= new double[4][4];
    private double near_plane, far_plane;
    private double aspect;
    private double FovY;


    /*The axes for model space are X-axis points towards right
    Y-axis points into the screen
    Z-axis points upwards */

    public Camera_Specifications (){
        SetCamera(0.0,0,0);
        SetLookDirection(0,1.0,0);
        SetCameraMatrix();
        SetPlane(10,200);
        SetFOv(60);
        SetAspectRatio((double)16/9);
    }


    public void SetCameraMatrix()
    {
    CameraMatrix=CameraSpace();
    }


    public void SetCamera(double CameraPosX, double CameraPosY, double CameraPosZ)
    {

        this.CameraPosX=CameraPosX;
        this.CameraPosY=CameraPosY;
        this.CameraPosZ=CameraPosZ;

    }

    public void SetLookDirection(double LookX,double LookY,double LookZ)
    {
        this.LookX=LookX;
        this.LookY=LookY;
        this.LookZ=LookZ;
    }

    public void SetPlane(double n,double f)
    {
     near_plane=n;
     far_plane=f;
    }

    public void SetAspectRatio(double A)
    {
        aspect=A;
    }

    public void SetFOv(double f)
    {
        FovY=f;
    }


    public double GetAspectRatio()
    {
        return aspect;
    }

    public double GetNear_plane()
    {
        return near_plane;
    }

    public double GetFar_plane()
    {
        return far_plane;
    }


    public double[][] GetCameraPos()
    {
        return new double[][]{{CameraPosX,CameraPosY,CameraPosZ}};
    }


    public double[][] GetLook()
    {
       return new double[][]{{LookX,LookY,LookZ}};

    }

    public double[][] GetCameraMatrix(){
        return CameraSpace();

    }

    public double[][] GetProjectionMatrix()
    {
        return Projection_Matrix();
    }


/*
    Takes in Camera position in world space and a look direction and returns the Matrix for Camera Transform
     i.e. changing world space to camera-space
      Camera Space is right-handed where x points to right z points upwards and y points inwards
*/


    private double[][]  CameraSpace() {
        //Global up direction
        double[][] up = {{0}, {0}, {1}};

        // To calculate Forward vector i.e. y-axis
        double  fx = Zero_checker(LookX - CameraPosX),
                fy = Zero_checker(LookY - CameraPosY),
                fz = Zero_checker(LookZ - CameraPosZ);

        double  MagF = Math.sqrt(Math.pow(fx, 2) + Math.pow(fy, 2) + Math.pow(fz, 2));
        // double[][] NF={{fx/MagF},{fy/MagF},{fz/MagF}};
        double  Fx = Zero_checker(fx / MagF),
                Fy =Zero_checker( fy / MagF),
                Fz = Zero_checker( fz / MagF);


        // To calculate Right vector (i.e. x-axis) = Cross product of Forward vector and Up vector
        double  ry = -fx,
                rz = 0;
        double  MagR = Math.sqrt(Math.pow(fy, 2) + Math.pow(ry, 2));
        double  Rx = Zero_checker( fy / MagR),
                Ry =Zero_checker( -fx / MagR),
                Rz = 0;


        //To calculate new Up Vector (i.e Z axis) = Right X Forward vector i.e Z vector

        double  Ux = Zero_checker( Ry * Fz - Rz * Fy),
                Uy =Zero_checker( Rz * Fx - Rx * Fz),
                Uz =Zero_checker( Rx * Fy - Ry * Fx);


        CameraMatrix = new double[][]{{Rx, Ry, Rz, Zero_checker(-CameraPosX)}, {Fx, Fy, Fz, Zero_checker(-CameraPosY)}, {Ux, Uy, Uz, Zero_checker(-CameraPosZ)}, {0, 0, 0, 1}};
        return CameraMatrix;
    }

    private double[][] Projection_Matrix()
    {
        double Fy=1/Math.tan(Math.toRadians(FovY/2));
        double f_n=far_plane-near_plane;
       // ProjectionMatrix=new double[][]{{Fy/aspect,0,0,0},{0,Fy,0,0},{0,0,far_plane/f_n,(-near_plane*far_plane)/f_n},{0,0,1,0}};
        ProjectionMatrix= new double[][]{{Fy/aspect,0,0,0},{0,far_plane/f_n,0,-(near_plane*far_plane)/f_n},{0,0,Fy,0},{0,1,0,0}};
        return ProjectionMatrix;
    }

    private double Zero_checker(double a)
    {
        if(a==-0)
            return 0;
        else
            return a;
    }
}

