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
 while (input.hasNext())
  {
    policyNumber = input.nextInt();
    input.nextLine();
    
    providerName = input.nextLine();
    firstName = input.nextLine();
    lastName = input.nextLine();
    
    age = input.nextInt();
    input.nextLine();
    
    smokingStatus = input.nextLine();
    
    height = input.nextDouble();
    weight = input.nextDouble();
    
    if (input.hasNextLine())
    {
      input.nextLine();
    } 
  
    
    Policy policy = new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight);
    policies.add(policy);
  }
  
    input.close();
    
    int smokerCount = 0;
    int nonSmokerCount = 0;
    
    for (Policy p : policies)
    {
      System.out.println("Policy Number: " + p.getPolicyNumber());
      System.out.println("Provider Name: " + p.getProviderName());
      System.out.println("Policyholder's First Name: " + p.getFirstName());
      System.out.println("Policyholder's Last Name: " + p.getLastName());
      System.out.println("Policyholder's Age: " + p.getAge());
      System.out.println("Policyholder's Smoking Status (smoker/non-smoker): " + p.getSmokingStatus());
      System.out.println("Policyholder's Height: " + p.getHeight() + " inches");
      System.out.println("Policyholder's Weight: " + p.getWeight() + " pounds");
      
      System.out.printf("Policyholder's BMI: %.2f%n", p.calculateBMI());
      System.out.printf("Policy Price: $%.2f%n", p.calculatePolicyPrice());
      
      // smoker count
      
      if (p.getSmokingStatus().equalsIgnoreCase("smoker"))
      {
        smokerCount++;
      }
      else
      {
        nonSmokerCount++;
      }
      
      System.out.println();
      System.out.println("The number of policies with a smoker is: " + smokerCount);
      System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
    }   
        
  }
    



}