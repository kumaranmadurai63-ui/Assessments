package String;

  public class Strings {

		public static void main(String[] args) {

			// **TODO** Auto-generated method stub

			String string="python Developer role";
			int vowels=0;
			int consonants=0;
			int spaces=0;
			for(int i=0;i<string.length();i++) {
				char check=string.charAt(i);

				if(check=='a'||check=='e'||check=='i'||check=='o'||check=='u'||
				   check=='A'||check=='E'||check=='I'||check=='O'||check=='U') {
					vowels++;

				}
				else if(check==' ') {
					spaces++;

				}
				else if((check>='a'&&check<='z')||(check>='A'&&check<='Z')) {
					consonants++;

				}

			}
			System.out.println("String:"+string);
			System.out.println("Vowels:"+vowels);
			System.out.println("Consonants:"+consonants);
			System.out.println("Spaces:"+spaces);

		}

	}
