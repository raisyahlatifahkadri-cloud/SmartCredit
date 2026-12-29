package com.smartcredit.model;
public abstract class Kredit implements LoanCalculator {
 private final String nama; private final double bungaTahunan;
 protected Kredit(String nama,double bungaTahunan){if(bungaTahunan<0)throw new IllegalArgumentException("Bunga tidak boleh negatif");this.nama=nama;this.bungaTahunan=bungaTahunan;}
 public String getNama(){return nama;} public double getBungaTahunan(){return bungaTahunan;}
 public abstract String getMetode();
}
