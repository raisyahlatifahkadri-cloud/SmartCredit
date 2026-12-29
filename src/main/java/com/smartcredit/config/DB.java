package com.smartcredit.config;
import java.sql.*;
public final class DB {
 private DB(){}
 private static final String URL=System.getenv().getOrDefault("SMARTCREDIT_DB_URL","jdbc:mysql://localhost:3306/smartcredit?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true");
 private static final String USER=System.getenv().getOrDefault("SMARTCREDIT_DB_USER","root");
 private static final String PASS=System.getenv().getOrDefault("SMARTCREDIT_DB_PASS","");
 public static Connection get() throws SQLException { return DriverManager.getConnection(URL,USER,PASS); }
}
