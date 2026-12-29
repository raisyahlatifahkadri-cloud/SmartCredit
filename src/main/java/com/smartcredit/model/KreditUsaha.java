package com.smartcredit.model;
public class KreditUsaha extends Kredit {
 public KreditUsaha(double bunga){super("Kredit Usaha",bunga);}
 @Override public String getMetode(){return "EFEKTIF";}
 @Override public LoanResult calculate(double p,double annualRate,int n){if(p<=0||n<=0)throw new IllegalArgumentException("Pokok dan tenor harus lebih dari nol");double i=annualRate/1200.0;double a=i==0?p/n:p*i/(1-Math.pow(1+i,-n));double total=a*n;return new LoanResult(a,total-p,total,p/n,(total-p)/n);}
}
