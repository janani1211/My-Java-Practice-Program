import java.util.Scanner;

public class StudentManagement{
  
  static String[] getSubjects(int studentClass, int group){

    if(studentClass == 10){
      retuen new String[]{"Tamil","English","Maths","Science", "Social Science"};
    }else if (studentClass == 11 || studentClass == 12){
      if(group == 1){
        //Bio maths
        return new String[]{"Tamil","English","Maths","Physics","Chemistry","Biology"};
      }else if{
        //computer Science
        return new String[]{ "Tamil","English","Maths","Physics","Chemistry","Computer Science"};
      }else if{
        //Pure Science
        return new String[]{"Tamil","English","Physics","Chemistry","Computer Science","Biology"};
      }else if{
        //Commerce
        return new String[]{"Tamil","English","Accountancy","Commerce","Economics","Business Maths"};
      }
    }
    return new String[0];
  }

  static String calculateGrade(double average){

    if(average >= 90){
      return "A+";
    }else if(average >= 80){
      return "B+";
    }else if(average >= 70){
      return "C+";
    }else if(average >= 60){
      return "D+";
    }
  }

  static void displayReport(String name, int rollNo, int studentClass, String groupName, String[] subjects, int[] marks,int total, double average,boolean hasFailed){
    System.out.println("=====================================================");
    System.out.println("\t\tSTUDENT REPORT CARD");
    System.out.println("=====================================================");

    System.out.println("Name          : " + name);
    System.out.println("Roll number   : " + rollNo);
    System.out.println("Class         : " + studentClass);

    if(studentClass == 11 || studentClass == 12){
      System.out.println("Group                  : " + groupName);
    }
    System.out.println("-----------------------------------------------------");
    System.out.println("Subject-wise Marks");
    System.out.println("-----------------------------------------------------");

    for(int i = 0; i < subjects.length;i++){
      if(marks[i] < 35){
        subjects[i] + " : " + marks[i] + "FAIL";
      }else{
        subjects[i] + " : " + marks[i] + "PASS";
      }
    }
  System.out.println("-----------------------------------------------------");
  System.out.println("Toatl       : " + total);
  System.out.println("Average     : %.2f%n " + average);
  System.out.println("Grade       : " + calculateGrade(average));
  System.out.println("-----------------------------------------------------");
  if(hasFailed){
    System.out.println("Overall Result : FAIL");
  }else{
    System.out.println("Overall Result : PASS");
  }
  System.out.println("=====================================================");
}
public static void main(String[]args){
  Scannersc = new Scanner(System.in);

  System.out.println("=====================================================");
  System.out.println("STUDENT MARK MANAGEMENT SYSTEM");
  System.out.println("=====================================================");

  System.out.println("Enter Student Name: ");
  String name = sc.nextLine();
  System.out.println("Enter Roll Number: ");
  int rollNo = sc.nextInt();
  System.out.println("Class (10/11/12)         : " + studentClass);
  int studentClass = sc.nextInt();

  if(studentClass != 10 && studentClass != 11 && studentClass != 12){
    System.out.println("Invalid class!");
    sc.close();
    return;
  }

  int group = 0;
  String groupName = "";

  if(studentClass == 11 || studentClass==12){
    System.out.println("Select Group");
    System.out.println("1. Bio Maths");
    System.out.println("2. Computer Science");
    System.out.println("3. Pure Science");
    System.out.println("4. Accounts / Commerce");
    System.out.println("Enter Group Number: ");
    group = sc.nextInt();

  if(group == 1){
      groupName  = "Bio Maths";
    }else if(group == 2){
      groupName = "Computer Science";
    }else if(group == 3){
      groupName = "Pure Science";
    }else if(group == 4){
      groupName == "Accounts / Commerce";
    }else{
      System.out.println("Invalid Group!");
      sc.close();
      return;
    }
  }
  String[] subjects = getSubjects(studentClass, group);
  if(subjects.length == 0){
    System.out.println("Subjects not available!");
    sc.close();
    return;
  }
  int[] marks = new int[subjects.length];
  int total = 0;
  boolean hasFailed = false;
  System.out.println("=====================================================");
  System.out.println("ENTER MARKS");
  System.out.println("=====================================================");

  for(int i = 0; i < subjects.length; i++){
    while(true){
      System.out.println("Enter " + subjects[i] + " Mark: ");
      int mark = sc.nextInt();
      if(mark < 0 || mark > 100){
        System.out.println("Invalid mark! Enter between 0 and 100.");
      }else{
        marks[i] = mark;
        total = total + mark;
        if(mark < 35){
          hasFailed = true;
        }
        break;
      }
    }
  }
  double average = (double )total / subjects.length;

  displayReport(name,rollNo,studentClass,groupName,subjects,marks,total,average,hasFailed);
  sc.close();
  }
}
