package day03_loops;

public class ForLoop {
  public static void main(String[] args) {
//	  for(int i = 1; i <= 3; i++){
//		    System.out.println(i);
//		}
//	  for(int i = 5; i >= 1; i--){
//		    System.out.println(i);
//		}
	  for(int i = 1; i <= 3; i++){

		    for(int j = 1; j <= 2; j++){
		        System.out.println(i + " " + j);
		    }

		}
	  for(int i=1; i<=4; i++) {
		  for(int j=1; j<=i; j++) {
			  System.out.print("*");	
		  }
		  System.out.println();
	  }
	  for(int i = 1; i <= 4; i++){

		    for(int j = 1; j <= i; j++){
		        System.out.print(j);
		    }

		    System.out.println();
		}
	  for(int i = 1; i <= 10; i++){

		    if(i == 5){
		        break;
		    }

		    System.out.println(i);
		}
	  for(int i = 1; i <= 5; i++){

		    if(i == 3){
		        continue;
		    }

		    System.out.println(i);
		}
  }
}
