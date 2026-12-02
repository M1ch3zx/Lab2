package edu.monmouth.lab2;

import java.util.Arrays;
import java.util.ArrayList;
import edu.monmouth.student.Student;

public class Lab2 {

    public static void main(String[] args) {

    	// STEP 5: Declare an array of ints
    	
        final int ARRAY_SIZE = 10;
        final int SECOND_SIZE = 5;
        final int STUDENT_SIZE = 5;
        
        
        int[] first = new int[ARRAY_SIZE];
        
        //STEP 6: Populate the array
        
        Arrays.fill(first,900);
        
        // STEP 7: Increase each element by its index 
        
        for (int i = 0; i < first.length; i++) {
            first[i] = first[i] + i;
        }
        
        // STEP 8: Copy the first five elements 
        
        int[] second = Arrays.copyOf(first, SECOND_SIZE);
        
        // STEP 9: Print all elements in second
        
        System.out.println("STEP 9: Second Array");
        System.out.println(Arrays.toString(second));
        
        // STEP 10: Instantiate five Student Objects 
        
        Student student1 = new Student("Emma", 18);
        Student student2 = new Student("Sophia", 20);
        Student student3 = new Student("Olivia", 19);
        Student student4 = new Student("Isabella", 22);
        Student student5 = new Student("Mia", 21);
        
        student1.setName("Emma");
        student2.setName("Sophia");
        student3.setName("Olivia");
        student4.setName("Isabella");
        student5.setName("Mia");
        
        // STEP 11: Declare an array of Students Objects 
        
        Student[] students = new Student[STUDENT_SIZE];
        
        // STEP 12: Populate the students array 
        
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;
        students[3] = student4;
        students[4] = student5;
   
        // STEP 13: Print all elements in students 
        
        System.out.println("\nSTEP 13: STUDENTS ARRAY");
        System.out.println(Arrays.toString(students));
        
        // STEP 14: Declare an ArrayList of Integers
        
        ArrayList<Integer> intList = new ArrayList<Integer>();
        
        // STEP 15: Transfer elements from first to intList
        
        for (int i = 0; i < first.length; i++) {
            intList.add(first[i]);
        }
        
        // STEP 16: Print all elements in intList
        
        System.out.println("\nSTEP 16: INTEGER ARRAYLIST");
        System.out.println(intList);

        // STEP 17: Locate and print the smallest value
        
        int smallest = intList.get(0);

        for (int i = 1; i < intList.size(); i++) {
            if (intList.get(i) < smallest) {
                smallest = intList.get(i);
            }
        }
        
        System.out.println("\nSTEP 17: SMALLEST VALUE");
        System.out.println(smallest);
        
     // STEP 18: Declare an ArrayList of Student objects
        
     ArrayList<Student> studentList = new ArrayList<Student>();
     
     // STEP 19: Insert each Student object
     studentList.add(student1);
     studentList.add(student2);
     studentList.add(student3);
     studentList.add(student4);
     studentList.add(student5);
     
     // STEP 20: Print the number of Student objects
     System.out.println("\nSTEP 20: NUMBER OF STUDENTS");
     System.out.println(studentList.size());
     
     // STEP 21: Locate the Student with the greatest age
     Student oldest = studentList.get(0);

     for (int i = 1; i < studentList.size(); i++) {
         if (studentList.get(i).getAge() > oldest.getAge()) {
             oldest = studentList.get(i);
         }
     }

     System.out.println("\nSTEP 21: OLDEST STUDENT");
     System.out.println(oldest);
        
        
    }
}



