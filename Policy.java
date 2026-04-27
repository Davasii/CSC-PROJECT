// Project

public class Policy
{
  private int policyNumber;
  private String providerName;
  private PolicyHolder policyHolder;
  private static int policyCount = 0;
  
  // constructor w/ no arguments
  
  public Policy()
  {
    policyNumber = 0;
    providerName = "";
    policyHolder = new PolicyHolder();
    policyCount++;
  }
  
  // constructor w/ arguments
  
  public Policy(int policyNumber, String providerName, PolicyHolder policyHolder)
  {
     this.policyNumber = policyNumber;
     this.providerName = providerName;
     this.policyHolder = policyHolder;
     policyCount++;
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
  
  public PolicyHolder getPolicyHolder()
  {
    return policyHolder;
  }
  
  public static int getPolicyCount()
  {
    return policyCount;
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
  
  public void setPolicyHolder(PolicyHolder policyHolder)
  {
   this.policyHolder = policyHolder;
  }
  
    
  /**
     Calculates the policy price.
     @return the policy price
  */
  
  public double calculatePolicyPrice()
  {
    double price  = 600.0;
    
    if (policyHolder.getAge() > 50)
    {
      price += 75;
    }
    
    if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
    {
      price += 100;
    }
    
    if (policyHolder.calculateBMI() > 35)
    {
      price += (policyHolder.calculateBMI() - 35) * 20;
    }
    
    return price;
   }
  
  @Override
  public String toString()
  {
   return "Policy Number: " + policyNumber + "\n" +
          "Provider Name: " + providerName + "\n" +
          policyHolder.toString() + "\n" +
          "Policy Price: $" + String.format("%.2f", calculatePolicyPrice());
  }

}