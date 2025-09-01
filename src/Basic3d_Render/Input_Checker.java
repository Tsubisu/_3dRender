package Basic3d_Render;
import java.util.Scanner;

public class Input_Checker

{

     public static <B> B  getSingleInput(Class <B> type,Scanner scanner, String prompt,String[] acceptable)
     {
          B k=null;
          String Input;
          String test;
          boolean valid= true;
          while(valid) {
              System.out.println(prompt);
              Input = scanner.next();
              test = scanner.nextLine();

              //The actual single input checking function
              if (!(test.trim()).isEmpty()) {
                  System.out.print("\033[H\033[2J");
                  System.out.flush();
                  System.out.println("Enter single " + type.getSimpleName() + " value");


              } else
                {
                  k=Input_Checker.input_parser(type, Input,acceptable);
                  if (k == null)
                    {
                      System.out.println("Enter the correct data type.\n\"The input data type parse may not be available\"");
                      break;
                    }
                  else
                    {
                      valid = false;
                    }


              }
          }
          return k;

     }



      // Parses the String to the data type specified by the Class type.
      // Returns null if parsing fails
     private static <B> B input_parser(Class<B> type, String Input,String[] acceptable)
     {
         B k= null;
         try
         {
             if (type == Integer.class) {

                k=type.cast(Integer.parseInt(Input));
             }
             else if (type == String.class)
             {
                k= type.cast(Input);
//               membershipChecker(k,acceptable);
             }

         }
         catch(NumberFormatException e)
         {
             return null;
         }
         return k;
     }

//     private static <B> void membershipChecker(B value, String[] acceptable)
//     {
//        for(B k: acceptable)
//        {
//
//        }
//     }
}
