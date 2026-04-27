// demo class 

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Project_Jose_Lopez
{
  public static void main(String[] args) throws IOException
  {
    File file = new File("PolicyInformation.txt");
    Scanner input = new Scanner(file);  // old code: Scanner input = new Scanner(System.in);
    
    ArrayList<Policy> policies = new ArrayList<>();
    
    int policyNumber;
    String providerName;
    String firstName;
    String lastName;
    int age;
    String smokingStatus;
    double height;
    double weight;
    
    // input
    System.out.print("Please enter the Policy Number: ");
    policyNumber = keyboard.nextInt();
    keyboard.nextLine();
    
    System.out.print("Please enter the Provider Name: ");
    providerName = keyboard.nextLine();
    
    System.out.print("Please enter the Policyholder's First Name: ");
    firstName = keyboard.nextLine();
    
    System.out.print("Please enter the Policyholder's Last Name: ");
    lastName = keyboard.nextLine();
    
    System.out.print("Please enter the Policyholder's Age: ");
    age = keyboard.nextInt();
    keyboard.nextLine();
    
    System.out.print("Please enter the Policyholder's Smoking Status (smoker/non-smoker): ");
    smokingStatus = keyboard.nextLine();
    
    System.out.print("Please enter the Policyholder's Height (in inches): ");
    height = keyboard.nextDouble();
    
    System.out.print("Please enter the Policyholder's Weight (in pounds): ");
    weight = keyboard.nextDouble();
    
    Policy policy = new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight);
    
    System.out.println();
    System.out.println("Policy Number: " + policy.getPolicyNumber());
    System.out.println("Provider Name: " + policy.getProviderName());
    System.out.println("Policyholder's First Name: " + policy.getFirstName());
    System.out.println("Policyholder's Last Name: " + policy.getLastName());
    System.out.println("Policyholder's Age: " + policy.getAge());
    System.out.println("Policyholder's Smoking Status: " + policy.getSmokingStatus());
    System.out.println("Policyholder's Height: " + policy.getHeight() + " inches");
    System.out.println("Policyholder's Weight: " + policy.getWeight() + " pounds");
    
    System.out.printf("Policyholder's BMI: %.2f%n", policy.calculateBMI());
    System.out.printf("Policy Price: $%.2f%n", policy.calculatePolicyPrice());
    
    keyboard.close();
        
  }




}