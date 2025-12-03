public class ReverseString{
public static void main(String[] args){
String str = "Hello Java!";
char[] arr = str.toCharArray();
String rev = "";

for(int i= arr.length-1;i>= 0;i--){
rev += arr[i];
}
System.out.println("Reversed String: " + rev );
}
}

