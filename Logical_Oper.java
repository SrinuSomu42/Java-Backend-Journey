public class Logical_Oper {
    public static void main(String[] args) {
    int a=10;
    int b=20;
    int x=14;
    int y=38;

    //Logical AND (&&) -Returns true only when both conditions are true.
    System.out.println("(a<b) && (x<y): "+((a<b) && (x>y)));

    //Logical OR (||) -Returns true if at least one condition is true.
    System.out.println("(a>b) || (x<y): " +((a>b) || (x<y)));

    //Logical Not(!) -Reverses the boolean result.
    System.out.println("(x-y): "+(!(x<y)));
}
}
