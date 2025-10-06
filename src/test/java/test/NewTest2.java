package test;

import java.util.LinkedHashSet;

import org.testng.annotations.Test;

public class NewTest2 {
  @Test
  public void DuplicatesOfCharacterInWord() {
	  System.out.println("Try programiz.pro");
	     
	     String str = "Nagalakshmi";
	     String res=" ";
	     LinkedHashSet<Character> l=new LinkedHashSet<>();
	     for(int i=0;i<str.length();i++)
	     {
	         l.add(str.charAt(i));
	     }
	     
	     for(Character c:l)
	     {
	         System.out.print(c);
	     }
  }
 
}
