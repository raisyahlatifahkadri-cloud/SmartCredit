package com.smartcredit.model;
public class KreditKendaraan extends Kredit {
 public KreditKendaraan(double bunga){super("Kredit Kendaraan",bunga);}
 @Override public String getMetode(){return "FLAT";}
 @Override public LoanResult calculate(double p,double r,int n){if(p<=0||n<=0)throw new IllegalArgumentException("Pokok dan tenor harus lebih dari nol");double interest=p*(r/100.0)*(n/12.0);return new LoanResult((p+interest)/n,interest,p+interest,p/n,interest/n);}
}
