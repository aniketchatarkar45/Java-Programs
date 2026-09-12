package com.aniket.exception_basics;

import java.util.*;

class InvalidLoanAmountException extends Exception
{
    @Override
    public String getLocalizedMessage()
    {
        return "Invalid Loan Amount";
    }
}

class InvalidCreditScoreException extends Exception
{
    @Override
    public String getLocalizedMessage()
    {
        return "Invalid Credit Score";
    }
}

class LowCreditScoreException extends Exception
{
    @Override
    public String getLocalizedMessage()
    {
        return "Credit Score too low";
    }
}

public class LoanApprovalApp
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        try(sc)
        {
        		IO.print("Enter Loan Amount: ");
            int loadAmt = sc.nextInt();
            
            IO.print("Enter Credit Score: ");
            int creditScore = sc.nextInt();

            if(creditScore > 850)
            {
                throw new InvalidCreditScoreException();
            }

            if(creditScore < 550)
            {
                throw new LowCreditScoreException();
            }

            if(loadAmt < 0)
            {
                throw new InvalidLoanAmountException();
            }
        }
        catch(InvalidCreditScoreException e)
        {
            IO.println("Error: "+e.getLocalizedMessage());
        }
        catch(LowCreditScoreException e)
        {
            IO.println("Error: "+e.getLocalizedMessage());
        }
        catch(InvalidLoanAmountException e)
        {
            IO.println("Error: "+e.getLocalizedMessage());
        }
        finally {
            IO.println("Loan Processing Completed");
        }
    }
}
