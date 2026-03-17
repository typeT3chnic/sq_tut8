public class Main {
    public static void main(String[] args) {
        
        int array[] = new int[5];
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] = 10+i;
            }
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
            System.out.println("nyeh");
        }
    }
}