import java.util.*;
public class Main{

	public static void main(String[] args){

		Scanner scn = new Scanner(System.in);

		int t = scn.nextInt();

		while(t-->0){
			
			int n = scn.nextInt();

			int arr[] = new int[n];

			inarr(arr,scn);

			int max = IMIN;

			for(int i=0;i<n;i++) max = Math.max(max,arr[i]);

			ArrayList<Integer> div = new ArrayList<>();

			for(int i=1;i*i<=n;i++){
				if(n%i!=0) continue;	
				div.add(i);
				if(n/i!=i){
					div.add(n/i);
				}
			}

			long ans = 0L;

			for(int divisor : div){

				for(int mod=2;mod<=max+1;mod++){ 
					
					StringBuilder originalHash = new StringBuilder();

					boolean flag = true;
					
					for(int i=0;i<n/divisor;i++){  // number of window

						StringBuilder currentHash = new StringBuilder();
						for(int j=i*divisor;j<(i+1)*divisor;j++){ // window itr
							if(i==0){
								originalHash.append(arr[j]%mod);
								originalHash.append('$');
							}
							currentHash.append(arr[j]%mod);
							currentHash.append('$');
						}
						if(!originalHash.toString().equals(currentHash.toString())){
							flag = false;
							break;
						}
						currentHash = new StringBuilder();
					}
					if(flag) {ans++; break;}
				}
			}

			ps(ans);

		}

	}
	
	static int MOD = 1000000007;
	static int IMAX = Integer.MAX_VALUE;
	static long LMAX = Long.MAX_VALUE;
	static int IMIN = Integer.MIN_VALUE;
	static long LMIN = Long.MIN_VALUE;
	static void ps(Object x){System.out.println(x);}
	static void pns(Object o){System.out.print(o);}
	static void inarr(int[] arr, Scanner scn){
		for(int i = 0; i < arr.length; i++){
			 int temp = scn.nextInt();
			 arr[i] = temp;
		}
	}
	static void lnarr(long[] arr, Scanner scn){
		for(int i = 0; i < arr.length; i++){
			long temp = scn.nextLong();
			arr[i] = temp;
		}
	}  
	static class Pair implements Comparable<Pair>{
		char x;
		int y;
		Pair(char x, int y){
			this.x = x;
			this.y = y;
		}
		public int compareTo(Pair o){
			return o.y-this.y;
		}
	}
	static class Tuple implements Comparable<Tuple>{
		int x;
		int y;
		int z;
		Tuple(int x, int y, int z){
			this.x = x;
			this.y = y;
			this.z = z;
		}
		public int compareTo(Tuple o){
			return this.x-o.x;
		}
	}
	static long lcm(long a, long b){
		return (a*b)/gcd(a,b);
	}
	static long gcd(long a, long b){
		while(a!=0){
			long temp = a;
			a = b%a;
			b = temp;
		}
		return b;
	}
	static long sumfind(long start, long end){
		return ((end-start+1)*(end+start)/2);
	}
	static void mergeSort(long[]a){long[]t=new long[a.length];ms(a,t,0,a.length-1);}
	static void ms(long[]a,long[]t,int l,int r){
		if(l>=r)return;
		int m=(l+r)>>1;
		ms(a,t,l,m);ms(a,t,m+1,r);
		int i=l,j=m+1,k=l;
		while(i<=m&&j<=r)t[k++]=a[i]<=a[j]?a[i++]:a[j++];
		while(i<=m)t[k++]=a[i++];
		while(j<=r)t[k++]=a[j++];
		for(i=l;i<=r;i++)a[i]=t[i];
}
}