package com.smartcredit.service;
import com.smartcredit.model.*;import java.util.*;
public class SmartService {
 public record Option(int months,LoanResult result,double ratio,String decision){}
 public List<Option> compare(double principal,double rate,double income,String method,int[] tenors){List<Option> out=new ArrayList<>();for(int n:tenors){Kredit k="EFEKTIF".equalsIgnoreCase(method)?new KreditUsaha(rate):new KreditKendaraan(rate);LoanResult r=k.calculate(principal,rate,n);double ratio=income<=0?100:r.monthlyInstallment()/income*100;String d=ratio<=30?"DIREKOMENDASIKAN":ratio<=40?"PERTIMBANGKAN":"DI LUAR ANGGARAN";out.add(new Option(n,r,ratio,d));}return out;}
 public String explain(List<Option> options){return options.stream().filter(o->o.ratio()<=30).min(Comparator.comparingDouble(o->o.result().totalPayment())).map(o->"Pilihan paling hemat yang memenuhi batas rasio 30% adalah tenor "+o.months()+" bulan.").orElse("Tidak ada tenor yang memenuhi batas rasio latihan 30%. Pertimbangkan pokok lebih kecil atau pendapatan lebih tinggi.");}
}
