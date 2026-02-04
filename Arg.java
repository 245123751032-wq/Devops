public class Arg{
	public static void main(String args[]){
		int len=args.length;
		System.out.println("Length: "+len+"\nArgs are: ");
		for(int i=0;i<len;i++){
			System.out.println(args[i]);
		}
	}
}

