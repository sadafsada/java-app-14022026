package com.codegnan.javaapp14022026.program;

import com.codegnan.javaapp14022026.findingname.FileHanding1;

public class MainProgram {

    public static void main(String[] args) {

        FileHanding1 fileHanding = new FileHanding1();
        //fileHanding.readFile2("C:\\Codegnan\\classroomExxamples\\eclipse-jee-workspace\\java-app-13022026\\sadaf.txt");
        fileHanding.readFile2("C:/Users/Sadaf/Downloads/SADAF-5.pdf");
        System.out.println();
        fileHanding.readFile2("C:/Users/Sadaf/Downloads/googleandroid.pdf");
    }
}