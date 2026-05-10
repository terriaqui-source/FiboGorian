public class FiboGorian{
	public static void main(String[] args){

		long[] fib = new long[20];
		fib[0] = 0;
		fib[1] = 1;
		int size = 2;
		while (true){
			long next = fib[size - 1] + fib[size - 2];
			if (next >= 150) break;
			fib[size] = next;
			size++;
		}

		System.out.print("Fibonacci (< 150): ");
		for (int i = 0; i < size; i++){ 
			System.out.print(fib[i] + " ");
		}
		System.out.println("\n");

		System.out.println("Euclid's Formula: \t a = m²-n² \t b = 2mn\t c = m²+n²");
		System.out.println("Fibonacci Link: \t m = f2+f3 \t n = f1");
		System.out.println();

		System.out.println("[f1,f2,f3,f4]\t" + "m=f2+f3 n=f1\t" + "a=m²-n² b=2mn c=m²+n²\t" + "a²+b²=c²");
		System.out.println("----------------------------------------------------------------------------------");

		for (int i = 0; i <= size - 4; i++) {
			long f1 = fib[i],  f2 = fib[i+1];
			long f3 = fib[i+2], f4 = fib[i+3];

			long m = f2 + f3;
			long n = f1;

			long a = m*m - n*n;
			long b = 2 * m * n;
			long c = m*m + n*n;

			boolean check = a*a + b*b == c*c;

			System.out.println("[" + f1 + "," + f2 + "," + f3 + "," + f4 + "]\t" + "m=" + m + " n=" + n + "\t" + "a=" + a + " b=" + b + " c=" + c + "\t" + check);
		}
	}
}