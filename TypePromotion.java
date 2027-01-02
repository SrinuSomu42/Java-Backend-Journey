public class TypePromotion {
    public static void main(String[] args) {
        byte a=10;
        byte b=30;
        int result=a*b;
        System.out.println(result);
        //result variable is a int datatype.
        //Why we wrote this means byte can store the value upto 127.
        //The result of a*b is more than 127 range so, we used int to store the result of that calculation.
    }
}
