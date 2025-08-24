import java.util.Scanner;

public class StringManipulation{
    public static void main(String[] args) {
		String str = "Java Programming";
		String str1 = new String("Java Programming");
		char[] charArray = {'J','a','v','a',' ','P','r','o','g','r','a','m','m','i','n','g'};
		String str2 = new String(charArray);
		
		if(str == str1){
			System.out.println("str1 and str : They are the same! OMGGG");
		}else{
			System.out.println("str1 and str : They are not the same! :(");
		}
		
		if(str1 == str2){
			System.out.println("str1 and str2 : They are the same! OMGGG");
		}else{
			System.out.println("str1 and str2 : They are not the same! :(");
		}
		
		if(str .equals(str2)){
			System.out.println("str  and str2 : They are the same! OMGGG");
		}else{
			System.out.println("str and str2 : They are not the same! :(");
		}
		
		System.out.println("Programming Quote : \n \t \"Code is poetry\"  - Unknown");
	}
}
		
		
		
		
		
			
		
		
		
		