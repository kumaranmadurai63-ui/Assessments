package String;

public class StringBuffer_StringBuilder {


		public static void main(String[] args) {

			// **TODO** Auto-generated method stub

			StringBuffer buffer= new StringBuffer("kumaran");
			System.out.println("Original word:"+buffer);
			System.out.println("Reverse word:"+buffer.reverse());

			System.out.println("-----------------");

			StringBuilder builder= new StringBuilder("kumara");
			System.out.println("Original word :"+builder);
			builder.append(" "+"ambika");
			System.out.println("Append word:"+builder);

		}

	}
