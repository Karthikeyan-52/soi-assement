package packge;
class por7 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int n = 2;   

        if (n >= 0 && n < arr.length) {
            System.out.println("Nth element = " + arr[n]);
        } else {
            System.out.println("Invalid index");
        }
    }
}
