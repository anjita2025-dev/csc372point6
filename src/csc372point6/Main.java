package csc372point6;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(5, "Sujata", "Denver"));
        students.add(new Student(2, "Anjita", "Seattle"));
        students.add(new Student(8, "Reitsuma", "Austin"));
        students.add(new Student(1, "Nirmala", "Boston"));
        students.add(new Student(10, "Samita", "Chicago"));
        students.add(new Student(3, "Mohammed", "Miami"));
        students.add(new Student(7, "Arin", "Phoenix"));
        students.add(new Student(4, "Huda", "Los Angeles"));
        students.add(new Student(6, "Iris", "Dallas"));
        students.add(new Student(9, "Amaya", "New York"));        
       
        System.out.println("Before sorting:");
        for (Student s : students) {
            System.out.println(s);
        }

        MergeSort.mergeSort(students, new RollNoComparator());
        
        System.out.println("\n-----------------------------\n");
        System.out.println("After sorting by roll number using comparator:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
