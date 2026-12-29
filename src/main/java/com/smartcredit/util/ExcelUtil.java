package com.smartcredit.util;
import org.apache.poi.ss.usermodel.*;import org.apache.poi.xssf.usermodel.XSSFWorkbook;import java.io.*;import java.util.*;
public class ExcelUtil {
 public static void export(String[] headers,List<String[]> rows,File file)throws IOException{try(Workbook w=new XSSFWorkbook();FileOutputStream out=new FileOutputStream(file)){Sheet sh=w.createSheet("Laporan");Row h=sh.createRow(0);for(int i=0;i<headers.length;i++)h.createCell(i).setCellValue(headers[i]);int n=1;for(String[] data:rows){Row r=sh.createRow(n++);for(int i=0;i<data.length;i++)r.createCell(i).setCellValue(data[i]==null?"":data[i]);}for(int i=0;i<headers.length;i++)sh.autoSizeColumn(i);w.write(out);}}
 // Format kolom Excel: NIK | Nama | Telepon | Alamat | Pendapatan
 public static List<String[]> importApplicants(File file)throws IOException{List<String[]> out=new ArrayList<>();try(InputStream in=new FileInputStream(file);Workbook w=WorkbookFactory.create(in)){Sheet sh=w.getSheetAt(0);for(int i=1;i<=sh.getLastRowNum();i++){Row r=sh.getRow(i);if(r==null)continue;String[] v=new String[5];for(int j=0;j<5;j++){Cell c=r.getCell(j);v[j]=c==null?"":new DataFormatter().formatCellValue(c).trim();}if(v[0].isBlank()||v[1].isBlank()||v[4].isBlank())continue;Double.parseDouble(v[4]);out.add(v);}}return out;}
}
