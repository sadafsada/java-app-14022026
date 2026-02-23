package com.codegnan.javaapp14022026.findingname;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.File;

public class FileHanding1 {
	public void  readFile2(String fileName) {
		File fileToRead=new File(fileName);
		try {
			FileInputStream inputStream=new FileInputStream(fileToRead);
			BufferedInputStream bufferedInputStream=new BufferedInputStream(inputStream);
			int data=0;
			long startTime=System.currentTimeMillis();
			System.out.println("File reading started");
		 do {
				
				data=bufferedInputStream.read();
			}while(data!=-1);
		long endTime=System.currentTimeMillis();
		System.out.println("file reading ended....");
		System.out.println("Time took......"+(endTime-startTime)+"ms");
			inputStream.close();
			
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
			
		}catch (IOException ioEx) {
			
			ioEx.printStackTrace();
		}
	}
}