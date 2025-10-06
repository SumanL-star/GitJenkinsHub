package test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.util.TreeSet;

import org.testng.annotations.AfterMethod;

public class NewTest1 {
  @Test
  public void addOfEvenOdd() {
	  int[] a = {10,20,30,40,50};
		try
		{
			for(int i=0;i<a.length;i=i+2)
			{
				System.out.println(a[i]+a[i+1]);
			}
		}
		catch(Exception e)
		{
			System.out.println(a[a.length-1]);
		}

  }
  
 
}
