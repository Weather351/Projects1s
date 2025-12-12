import java.util.Scanner; 

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       // variables 
       String lettergrade;
       int courses;
       String courseName;
       int studentsinfo;
       int assignmentCount;
     // most of these wouldn't add correctly so I started them back at 0 OUTSIDE of the loop so they would add correctly and the varaible would not be intalzied 
      double aboveeighty = 0.0;
      double belowseventy = 0.0;
      double Scholorshipmoney;
      double totalGrades = 0.0;
      double courseTotalGrades;
      
     
      

        System.out.print("How many courses are you entering for this? ");
        courses = sc.nextInt();
        sc.nextLine(); // Clear buffer

    for (int i = 1; i <= courses; i++) {
        System.out.print("What is the name of Course number " + i + "? ");
         courseName = sc.nextLine();

        System.out.print("How many students are in this course? ");
         studentsinfo = sc.nextInt();
        sc.nextLine(); // Clear buffer

        int[] studentIds = new int[studentsinfo];
        String[] studentFirstNames = new String[studentsinfo];
        String[] studentLastNames = new String[studentsinfo];
        double[] studentGrades = new double[studentsinfo];
        double[] weightedGrades = new double[studentsinfo];
        
            // This will store total or average grade
            //This will do the caculations for the course average 
            
            
            // ask for the students info
    for (int j = 0; j < studentsinfo; j++) {
    System.out.print("Enter student " + (j + 1) + " ID: ");
    studentIds[j] = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter the student's first name: ");
    studentFirstNames[j] = sc.nextLine();

    System.out.print("Enter the student's last name: ");
    studentLastNames[j] = sc.nextLine();

    System.out.print("How many assignments do you plan to add? ");
     assignmentCount = sc.nextInt();
    sc.nextLine();

    double weightedgrade = 0.0; 
    double finalGrade = 0.0;
    // reset per student when i ran it, it kept adding them together so i had to set it to 0 after each student. 
    // it outide of this loop but since we are adding counter to them it best if they set to 0.0 that way it can add the numbers in correctly

    for (int r = 0; r < assignmentCount; r++) {
        System.out.print("Enter the type of assignment (SLO, Program, Discussion, Exam): (Enter )" );
        String assignmentType = sc.nextLine();

        while (true) {
            try {
                System.out.print("Enter the student's grade for this assignment (0-100): ");
                int grade = sc.nextInt();
                sc.nextLine();
                // bad way to place the break the infinite loop ill try to fix it on Monday but if the user enter -1 it ends the program. 
                if (grade == -1) {
                 System.out.println("Exiting program early by user request.");
                 System.exit(0);  // Ends the whole program immediately
}

                if (grade < 0 || grade > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                    continue;
                }

                System.out.print("Would you like to add Extra credit (0-5 points)? ");
                int extraCredit = sc.nextInt();
                sc.nextLine();

                if (extraCredit < 0 || extraCredit > 5) {
                    System.out.println("Extra credit must be between 0 and 5.");
                    continue;
                }

                 finalGrade = grade + extraCredit;

                // Accumulate weighted grade
                if (assignmentType.equalsIgnoreCase("Discussion")) {
                    weightedgrade += 0.15 * finalGrade;
                } else if (assignmentType.equalsIgnoreCase("Exam")) {
                    weightedgrade += 0.20 * finalGrade;
                } else if (assignmentType.equalsIgnoreCase("Program")) {
                    weightedgrade += 0.30 * finalGrade;
                } else if (assignmentType.equalsIgnoreCase("Slo")) {
                    weightedgrade += 0.35 * finalGrade;
                }

                break;

            } catch (Exception e) {
                System.out.println("Invalid input.");
                sc.nextLine(); // clear bad input
            } // this is used for when the information entered is wrong and has to restart so it would catch the bad info and use nextline to clear it. 
        }
    }
    // this should print out after each class the studetns and the scholorship ammount they earned
    double scholarship = scholarshipAmount(weightedgrade);
    System.out.printf("Student: %s %s | Final Grade: %.2f | Scholarship: $%.2f\n",
        studentFirstNames[j], studentLastNames[j], weightedgrade, scholarship);
    


    studentGrades[j] = weightedgrade;
// this is the counter for if student have above and 80 and below a 70 
    if (weightedgrade >= 80) {
        aboveeighty += 1;
    } else if (weightedgrade <= 70) {
        belowseventy += 1;
    }
      totalGrades += weightedgrade;
     
       

}

System.out.println("Students >80: " + aboveeighty);
System.out.println("Students <70: " + belowseventy);
//method for the scholorships it printed in the method so you just have to declare it. 
scholarships(studentFirstNames, studentLastNames, studentGrades);

courseTotalGrades = 0.0;
for (int h = 0; h < studentsinfo; h++) {
    courseTotalGrades += studentGrades[h];
}
double courseAverage = courseTotalGrades / studentsinfo;
System.out.printf("Course: %s | Average Grade: %.2f\n", courseName, courseAverage);
}
}
        // methods
 // method for the letter grade you divide the grade by 10. For example:
 // 88.9 is what they had 88.9/ 10 = 8.89 so it would go as return B. just a weird way i like to write it. 
 public static String getlettergrade (int finalGrade){
    switch(finalGrade / 10 ){
        case 10: // for a perfect 100 
        case 9:
         return "A";
        case 8:
         return "B";
        case 7:
         return "C";
         case 6:
         return "D";
        default:
         return "F";
            }
        }

public static double scholarshipAmount (double weightedgrade){
    // the scholorship ammmount i just did return 0 because I got lazy. 
   
    if (weightedgrade >= 95 && weightedgrade <= 100){
        return 750.0;
    }
    else if (weightedgrade >= 90){
        return 500.0;
    }
    else if (weightedgrade >= 85){
        return 250.0;
    }
    else{
           return 0;
    }
  
    }
    public static void scholarships(String[] firstNames, String[] lastNames, double[] grades) {
    System.out.println("\n--- Scholarship Awards ---");
    for (int t = 0; t < grades.length; t++) { // it counts the amount of grades that are inputed with length. 
        double grade = grades[t]; //creates a varaible double grades and stores it.
        //if the student got an 85 or above it would print out the student and their grade and the amount use method from the scholorship ammount 
        if (grade >= 85) { 
            double amount = scholarshipAmount(grade);
            System.out.printf("Student: %s %s | Average: %.2f | Scholarship: $%.2f\n",
      firstNames[t], lastNames[t], grade, scholarshipAmount(grade));
        }
    }
        }
//i wrote this weird but basically it takes the smallest value as the highest and if it looks in the array and find another one thats higher then it repalce and returns the max grade. 
public static double highestGrade(double[] grades) {
    double maxGrade = Double.MIN_VALUE;
    // weird loop but baically it goes threw the array one by one for each loop
    for (double grade : grades) {
        if (grade > maxGrade) {
            maxGrade = grade;
        }
    }
    
    return maxGrade;
}
// ngl I had some help with this part but basically the reverse of the highet grade.
public static double lowestGrade(double[] grades) {
    double minGrade = Double.MAX_VALUE;
    
    for (double grade : grades) {
        if (grade < minGrade) {
            minGrade = grade;
        }
    }
    
    return minGrade;
}
 
}
