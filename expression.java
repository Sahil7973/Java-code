public class expression {
    public static void main(String args[]){
    
    byte a =5;
    char b= 6;
    short c=2;
    int d = a+b/c;
    System.out.println((int) d);// the value has automatically converted into largest possible data type which is bigger in size i.e int

    float e= 5.0f;
    long f= 5;
    double g= 2.999;
    System.out.println(e+g/f); // the value has automatically converted into largest possible data type which is bigger in size i.e double
    }
}
