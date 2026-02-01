import java.util.Scanner;

class StudentArray {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter the numbers of subjects: ");
		int numberOfSubject = scanner.nextInt();

		int[] marks = new int[numberOfSubject];

		System.out.println("Total Subject: " + marks.length);

		int total =0;

		for(int i=0; i<marks.length; i++) {
			System.out.print("Enter mark for the subject" + (i+1) + ": ");
			marks[i] = scanner.nextInt();

			total += marks[i];
		}

		System.out.print("\n\n");
		System.out.println("___RESULT___");
		for(int i=0; i<marks.length; i++) {
			System.out.println("subject-" + (i+1) + ": " + marks[i]);
		}

		System.out.println("Total Marks: " + total);

		int averageMark = total/numberOfSubject;
		System.out.println("Average Marks: " + averageMark);

		if(averageMark >= 90)
			System.out.println("Grade: A");
		else if(averageMark >= 80)
			System.out.println("Grade: B");
		else if(averageMark>= 70)
			System.out.println("Grade: C");
		else
		 System.out.println("Grade: D");
		
	}
} 