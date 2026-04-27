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
  }
    



}