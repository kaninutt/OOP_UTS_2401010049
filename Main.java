import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EWallet dompet = new EWallet();
        Scanner input = new Scanner(System.in);

        // input data
        dompet.inputData();

        int pilihan;

        // looping menu
        do {
            dompet.tampilkanMenu();
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    dompet.cekSaldo();
                    break;

                case 2:
                    dompet.topUp();
                    break;

                case 3:
                    dompet.transaksi();
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan E-Wallet!");
                    break;

                default:
                    System.out.println("❌ Pilihan tidak valid!");
            }

        } while (pilihan != 4);
    }
}