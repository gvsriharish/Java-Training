class DsQuestions {

    static void display(int arr[]) {
        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    static void reverseSubArray(int arr[], int l, int R) {

        while (l < R) {

            int temp = arr[l];
            arr[l] = arr[R];
            arr[R] = temp;

            l++;
            R--;  // Move right pointer towards left
        }
    }

    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        int arr[] = {1, 2, 3, 4, 5, 6, 8};

        // System.out.println("Enter a left: ");
        // int l = sc.nextInt();

        // System.out.println("Enter a right: ");
        // int R = sc.nextInt();

        display(arr);

        reverseSubArray(arr, 1, 5);

        display(arr);
    }
}