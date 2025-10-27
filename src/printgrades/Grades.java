/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */
public class Grades { 
    public enum GradeCode {
        A_plus , A, B, C, INVALID;

        // Convert a String to enum safely
        public static GradeCode fromString(String code) {
            if (code == null) return INVALID;
            switch (code.trim().toUpperCase()) {
                case "A+": return A_plus;
                case "A": return A;
                case "B": return B;
                case "C": return C;
                default: return INVALID;
            }
        }
    }
  public void gradeDetail(String code)
{
    GradeCode grade = GradeCode.fromString(code);
  switch(code.toUpperCase())
        {
        case "A+": System.out.println("EXCELLENT");
        break;
        case "A": System.out.println("VERY GOOD");
        break;
        case "B":
        System.out.println("GOOD");
        break;
        case "C": 
            System.out.println("SATISFACTORY");
        break;
        default:
         System.out.println("NOT VALID CODE");
        break;
        }
}
}
