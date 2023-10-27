package com.yq.jdbc;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class test {
    public static void main(String[] args) throws FileNotFoundException {
        Properties pro = new Properties();
        FileInputStream fis = new FileInputStream("src\\jdbc.properties");
        System.out.println(fis);
        test test1 = new test();
    }
}
