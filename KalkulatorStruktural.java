import java.util.Scanner;

public class KalkulatorStruktural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double angka1, angka2, hasil = 0; 
        char operator; 
                            
        System.out.print("Masukkan angka pertama: ");
        angka1 = sc.nextDouble();

        System.out.print("Masukkan operator (+ atau -): ");
        operator = sc.next().charAt(0);

        System.out.print("Masukkan angka kedua: ");
        angka2 = sc.nextDouble();

        if (operator == '+') {
            hasil = angka1 + angka2;
        } else if (operator == '-') {
            hasil = angka1 - angka2;
        } else {
            System.out.println("Operator tidak valid! Hanya boleh + atau -");
            return;
        }

        System.out.println("Hasil: " + hasil);
    }
}
