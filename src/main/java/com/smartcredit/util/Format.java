package com.smartcredit.util;
import java.text.NumberFormat;import java.util.Locale;
public final class Format {private Format(){} public static String rupiah(double v){return NumberFormat.getCurrencyInstance(new Locale("id","ID")).format(v);} }
