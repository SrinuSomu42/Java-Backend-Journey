public class Incre_Decre {
    public static void main(String[] args) {
        int a=10;
        int result =a++;
        //The result will store the value of a is 10.
        //In Post Increment first it fetch the value and then increments.
        System.out.println(result);
        int result1=++a;
        //Here, the result will store the value of a is 11.
        //In Pre-Increment first it increases the value and then fetch.
        System.out.println(result1);
    }
}
