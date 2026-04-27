// Project

public class Policy
{
  private int policyNumber;
  private String providerName;
  private String firstName;
  private String lastName;
  private int age;
  private String smokingStatus;
  private double height;
  private double weight;
  
  // constructor w/ no arguments
  
  public Policy()
  {
    policyNumber = 0;
    providerName = "";
    firstName = "";
    lastName = "";
    age = 0;
    smokingStatus = "";
    height = 0.0;
    weight = 0.0;
  }
  
  // constructor w/ arguments
  
  public Policy(int policyNumber, String providerName, String firstName, String lastName, int age, String smokingStatus, double height, double weight)
  {
     this.policyNumber = policyNumber;
     this.providerName = providerName;
     this.firstName = firstName;
     this.lastName = lastName;
     this.age = age;
     this.smokingStatus = smokingStatus;
     this.height = height;
     this.weight = weight;
  }
  
  // getters
  /**
    Returns the policy number
    @return the policy number
  */
  
  public int getPolicyNumber()
  {
   return policyNumber;
  }
  
  public String getProviderName()
  {
    return providerName;
  }
  
  public String getFirstName()
  {
   return firstName;
  }
  
  public String getLastName()
  {
   return lastName;
  }
  
  public int getAge()
  {
   return age;
  }
  
  public String getSmokingStatus()
  {
   return smokingStatus;
  }
  
  public double getHeight()
  {
   return height;
  }
  
  public double getWeight()
  {
   return weight;
  }
  
  // setters
  
  /**
     Sets the policy number
     @param policyNumber the policy number
  */
  
  public void setPolicyNumber(int policyNumber)
  {
    this.policyNumber = policyNumber;
  }
  
  public void setProviderName(String providerName)
  {
   this.providerName = providerName;
  }
  
  public void setFirstName(String firstName)
  {
   this.firstName = firstName;
  }
  
  public void setLastName(String lastName)
  {
   this.lastName = lastName;
  }
  
  public void setAge(int age)
  {
   this.age = age;
  }
  
  public void setSmokingStatus(String smokingStatus)
  {
   this.smokingStatus = smokingStatus;
  }
  
  public void setHeight(double height)
  {
   this.height = height;
  }
  
  public void setWeight(double weight)
  {
   this.weight = weight;
  }
  
  /**
     Calculates the policyholder's BMI
     @return the policyholder's BMI
  */
  
  public double calculateBMI()
  {
    return (weight * 703) / (height * height);
  }
  
  /**
     Calculates the policy price.
     @return the policy price
  */
  
  public double calculatePolicyPrice()
  {
    double price  = 600.0;
    
    if (age > 50)
    {
      price += 75;
    }
    
    if (smokingStatus.equalsIgnoreCase("smoker"))
    {
      price += 100;
    }
    
    if (calculateBMI() > 35)
    {
      price += (calculateBMI() - 35) * 20;
    }
    
    return price;
  }
  


}