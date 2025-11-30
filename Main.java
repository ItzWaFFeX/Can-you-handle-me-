public class Main{
    public static void main(String[] args) {
        try{
            int a = 10;
            int b = 0;
            int result = a / b;
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by 0");
        }
        finally {
            System.out.println("This always runs no matter what");
        }
    }

}
    
