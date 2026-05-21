package main.java.review1;

import java.util.*;

interface IApprovable{

    boolean approveLoan();
    double calculateEMI();
}

class Application{

    private String name;
    private int creditScore;
    private double income;
    private double loanAmount;

    public Application(String name, int creditScore, double income, double loanAmount){
        this.name = name;
        this.creditScore = creditScore;
        this.income = income;
        this.loanAmount = loanAmount;
    }

    public String getName() {
        return name;
    }

    public int getCreditScore(){
        return creditScore;
    }

    public double getIncome(){
        return income;
    }

    public double getLoanAmount(){
        return loanAmount;
    }
}

abstract class LoanApplication implements IApprovable{

    protected Application application;
    protected String loanType;
    protected int term;
    protected double interestRate;
    protected String status;

    public LoanApplication(Application application, String loanType, int term, double interestRate){
        this.application = application;
        this.loanType = loanType;
        this.term = term;
        this.interestRate = interestRate;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

}

class homeLoan extends LoanApplication{

    public homeLoan(Application application, int term, double interestRate) {
        super(application, "HomeLoan", term, interestRate);
    }

    public boolean approveLoan(){
        if(application.getCreditScore() >= 750 && application.getIncome() >= 40000){
            setStatus("Approveeddddd");
            return true;
        }
        setStatus("Rejected");
        return false;
    }

    public double calculateEMI(){
        double P = application.getLoanAmount();
        double R = interestRate/(12 * 100);
        int N = term;

        return P * R * Math.pow(1+R, N) / (Math.pow(1+R, N) - 1);
    }
}

class AutoLoan extends LoanApplication{


    public AutoLoan(Application application, int term, double interestRate) {
        super(application, "AutoLoan", term, interestRate);
    }

    public boolean approveLoan(){
        if(application.getCreditScore() >= 730 && application.getIncome() >= 40000){
            setStatus("Approveeddd");
            return true;
        }
        setStatus("Rejected");
        return false;
    }

    public double calculateEMI(){
        double P = application.getLoanAmount();
        double R = interestRate/(12*100);
        int N = term;

        return P * R * Math.pow(1+R, N) / (Math.pow(1+R, N) - 1);
    }
}

public class LoanBuddy {
    public static void main(String[] args) {

        List<LoanApplication> loan = new ArrayList<>();

        loan.add(new homeLoan(new Application("Rahul", 750, 60000, 500000), 60, 7.5));
        loan.add(new AutoLoan(new Application("Sneha", 600, 25000, 200000), 36, 12));
        loan.add(new AutoLoan(new Application("Amit", 720, 40000, 300000), 48, 9));

        for(LoanApplication loans : loan){

            System.out.println("Applicant : " + loans.application.getName());
            System.out.println("Loan Type : " + loans.loanType);

            if(loans.approveLoan()){
                System.out.println("Status : " + loans.getStatus());
                System.out.println("EMI : " + loans.calculateEMI());
            }
            else{
                System.out.println("Status : " + loans.getStatus());
            }


        }
    }

}