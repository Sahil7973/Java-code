public class recursioin {
   

    // decreasing order with recursion function

    public static void printdec(int n){
        if (n==1) {                     //Base case to stop the recusrsive function otherwise it will show stackoverflow error and output will not get displayed
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        printdec(n-1);
    }

    //increasing order with recusrion function
    public static void print_in(int m) {
        
        if(m==1){
            System.out.print(m+" ");
            return;
        }
        print_in(m-1);
        System.out.print(m+" ");
        
    }

    //factorial

    public static int fact(int n) {
        if(n==0){
            return 1;
        }
        int f = n * fact(n-1);
        return f;
    }

    //fibonacci series
    public static int fib(int n) {
        if(n==0 || n==1){
            return n;
        }
        int fnm1 = fib(n-1);
        int fnm2 = fib(n-2);
        int f = fnm1+fnm2;
        return f;
    }

    //is array sorted or not

    public static boolean isSorted(int[] arr, int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    // occurance of element at which index
    public static int index(int[] arr,int i, int key){
        if(arr[i] == key){
            return i;
        }
        return index(arr, i-1, key);
    }

    //raise to power
    public static int raise_power(int n, int i){
       
       
        if(i==0){
            return 1;
        }
        
        return n*raise_power(n, i-1);
    }

    public static int optimized_power(int n, int i){
        if(i==0){
            return 1;
        }

        int halfPower = optimized_power(n, i/2);
        halfPower = halfPower * halfPower;
        if(i%2!=0){
            halfPower = n*halfPower;
        }
        return halfPower;
    }

    // tilling problem

    public static int tilling_problem(int n){
        if(n==0 || n==1){
            return 1;
        }
        int fnm1 = tilling_problem(n-1);
        int fnm2 = tilling_problem(n-2);
        return fnm1+fnm2;
    }

    //removing repeated element from the string
    public static void repeatchar(String str, int idx, StringBuilder newStr, boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);

        //check for lower case
        if(currChar >='a' && currChar <='z'){
        if(map[currChar - 'a'] == true){
           repeatchar(str, idx+1, newStr, map);
        }
        else{
            map[currChar-'a'] = true;
             repeatchar(str, idx+1, newStr.append(currChar), map);
        }
    }
    else{//skip the uppercase 
        repeatchar(str, idx+1, newStr, map);
    }
    }

    //pairing problem Goldman sachs
    public static int pairing(int n){
        if(n==1 || n==2){
            return n;
        }
        int fnm1 = pairing(n-1);
        int fnm2 = pairing(n-2);
        int totalways = fnm1 + fnm1*fnm2;
        return totalways;
    }

    // binary number
    public static void binary(int n, int lastplce, String Str){
        if(n==0){
            System.out.println(Str);
            return;
        }
        
        binary(n-1, 0, Str+"0");
        
        if(lastplce == 0){
            binary(n-1, 1, Str+"1");
        }
    }

    public static void main(String[] args) {
        int n=5;
        // printdec(n);
        // int m = 20;
        // print_in(m);
        // System.out.println(fact(n));
        // System.out.println(fib(n));
        // for(int i=0; i<n; i++){
        //     System.out.print(fib(i)+" ");
        // }
        // int[] arr = {1,5,6,9,45,10,5,6,9};
        // System.out.println(isSorted(arr, 0));

        // System.out.println(index(arr, arr.length-1, 5));

        // System.out.println(raise_power(2, 10));
        // System.out.println(optimized_power(2, 10));

        // System.out.println(tilling_problem(2));

        // String str = "hollywood in paris";
        // repeatchar(str, 0, new StringBuilder (" "), new boolean[26]);

        // System.out.println(pairing(3));

        binary(3, 0,"");

    }
    
}
