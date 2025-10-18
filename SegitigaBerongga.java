import java.util.Scanner;

public class SegitigaBerongga {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;

        System.out.print("Masukkan Nilai Tinggi =");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 2 - 1; j++) {

                System.out.print(
                    (j == n - i + 1 || j == n + i - 1 || i == n)
                    ? "*"
                    : " "
                );
            }
            System.out.println();
        }
        input.close();
    }
}