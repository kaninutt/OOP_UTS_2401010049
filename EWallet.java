import java.util.Scanner;

public class EWallet {

    // Propertinya
    private String namaUser;
    private int saldo = 0; // default 0
    private String noHP;
    private String email;

    Scanner input = new Scanner(System.in);

    // input data (nama, no hp, email)
    public void inputData() {
        System.out.print("Masukkan Nama User: ");
        namaUser = input.nextLine();

        System.out.print("Masukkan No HP: ");
        noHP = input.nextLine();

        System.out.print("Masukkan Email: ");
        email = input.nextLine();
    }

    // menampilkan menu
    public void tampilkanMenu() {
        System.out.println("\n=== E-WALLET MENU ===");
        System.out.println("Nama User : " + namaUser);
        System.out.println("No HP     : " + noHP);
        System.out.println("Email      : " + email);
        System.out.println("1. Cek Saldo");
        System.out.println("2. Top Up");
        System.out.println("3. Transaksi");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu: ");
    }

    // buat cek saldo
    public void cekSaldo() {
        System.out.println("Saldo anda: " + saldo);
    }

    // top up
    public void topUp() {
        System.out.print("Masukkan jumlah top up: ");
        int topUp = input.nextInt();

        if (topUp <= 0) {
            System.out.println("❌ Jumlah tidak valid!");
        } else {
            saldo += topUp;
            System.out.println("✅ Top up berhasil!");
        }
    }

    // transaksi
    public void transaksi() {
        System.out.print("Masukkan jumlah transaksi: ");
        int transaksi = input.nextInt();

        if (transaksi <= 0) {
            System.out.println("❌ Jumlah tidak valid!");
        } else if (transaksi > saldo) {
            System.out.println("❌ Saldo tidak cukup!");
        } else {
            saldo -= transaksi;
            System.out.println("✅ Transaksi berhasil!");
        }
    }
}