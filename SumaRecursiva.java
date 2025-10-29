public class sumaRecursiva {
    public static int sumaRecursiva(int num) {
        if (num <= 1) {
            return num;
        }
        return num + sumaRecursiva(num - 1);
    }

    public static void main(String[] args) {
        System.out.println(sumaRecursiva(6)); 
    }
}