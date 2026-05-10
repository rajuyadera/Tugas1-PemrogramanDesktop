import java.util.Scanner;

class Menu {
    String[] menuMakanan = { "Nasi Padang", "Nasi Goreng", "Ayam Bakar", "Bebek Goreng" };
    int[] hargaMakanan = { 15000, 20000, 25000, 30000 };

    String[] menuMinuman = { "Es Teh", "Es Jeruk", "Air Mineral", "Kopi" };
    int[] hargaMinuman = { 10000, 10000, 5000, 5000 };

    public void showMenu() {
        System.out.println("=== MENU MAKANAN ===");
        System.out.println("- " + menuMakanan[0] + " : Rp " + hargaMakanan[0]);
        System.out.println("- " + menuMakanan[1] + " : Rp " + hargaMakanan[1]);
        System.out.println("- " + menuMakanan[2] + " : Rp " + hargaMakanan[2]);
        System.out.println("- " + menuMakanan[3] + " : Rp " + hargaMakanan[3]);

        System.out.println("=== MENU MINUMAN ===");
        System.out.println("- " + menuMinuman[0] + " : Rp " + hargaMinuman[0]);
        System.out.println("- " + menuMinuman[1] + " : Rp " + hargaMinuman[1]);
        System.out.println("- " + menuMinuman[2] + " : Rp " + hargaMinuman[2]);
        System.out.println("- " + menuMinuman[3] + " : Rp " + hargaMinuman[3]);
    }

    public void showDrinkOnly() {
        System.out.println("=== MENU MINUMAN ===");
        System.out.println("- " + menuMinuman[0] + " : Rp " + hargaMinuman[0]);
        System.out.println("- " + menuMinuman[1] + " : Rp " + hargaMinuman[1]);
        System.out.println("- " + menuMinuman[2] + " : Rp " + hargaMinuman[2]);
        System.out.println("- " + menuMinuman[3] + " : Rp " + hargaMinuman[3]);
    }

    public int getHarga(String namaMenu) {
        if (namaMenu.equalsIgnoreCase(menuMakanan[0])) {
            return hargaMakanan[0];
        } else if (namaMenu.equalsIgnoreCase(menuMakanan[1])) {
            return hargaMakanan[1];
        } else if (namaMenu.equalsIgnoreCase(menuMakanan[2])) {
            return hargaMakanan[2];
        } else if (namaMenu.equalsIgnoreCase(menuMakanan[3])) {
            return hargaMakanan[3];
        } else if (namaMenu.equalsIgnoreCase(menuMinuman[0])) {
            return hargaMinuman[0];
        } else if (namaMenu.equalsIgnoreCase(menuMinuman[1])) {
            return hargaMinuman[1];
        } else if (namaMenu.equalsIgnoreCase(menuMinuman[2])) {
            return hargaMinuman[2];
        } else if (namaMenu.equalsIgnoreCase(menuMinuman[4])) {
            return hargaMinuman[3];
        } else {

            return 0;
        }
    }
}

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu menuRestoran = new Menu();

        System.out.println("=============================================");
        System.out.println("        Selamat Datang Di Restoran Kami!");
        System.out.println("=============================================");

        menuRestoran.showMenu();

        System.out.println("\n=============================================");
        System.out.println("Silahkan masukan pesanan anda ( Maksimal 4 Menu )");
        System.out.println("Format: Nama Menu - Jumlah (Contoh: Nasi Padang = 2)");
        System.out.println("Ketik 'selesai' untuk Menyelesaikan Pesanan ");
        System.out.println("=============================================");

        String nama1 = "", nama2 = "", nama3 = "", nama4 = "";
        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;
        int harga1 = 0, harga2 = 0, harga3 = 0, harga4 = 0;

        System.out.print("Pesanan 1: ");
        String pesanan1 = input.nextLine();
        if (!pesanan1.equalsIgnoreCase("selesai")) {
            if (pesanan1.contains("=")) {
                String[] split1 = pesanan1.split("=");
                nama1 = split1[0].trim();
                qty1 = Integer.parseInt(split1[1].trim());
                harga1 = menuRestoran.getHarga(nama1);
            }

            System.out.print("Pesanan 2: ");
            String pesanan2 = input.nextLine();
            if (!pesanan2.equalsIgnoreCase("selesai")) {
                if (pesanan2.contains("=")) {
                    String[] split2 = pesanan2.split("=");
                    nama2 = split2[0].trim();
                    qty2 = Integer.parseInt(split2[1].trim());
                    harga2 = menuRestoran.getHarga(nama2);
                }

                System.out.print("Pesanan 3: ");
                String pesanan3 = input.nextLine();
                if (!pesanan3.equalsIgnoreCase("selesai")) {
                    if (pesanan3.contains("=")) {
                        String[] split3 = pesanan3.split("=");
                        nama3 = split3[0].trim();
                        qty3 = Integer.parseInt(split3[1].trim());
                        harga3 = menuRestoran.getHarga(nama3);
                    }
                    System.out.print("Pesanan 4: ");
                    String pesanan4 = input.nextLine();
                    if (!pesanan4.equalsIgnoreCase("selesai")) {
                        if (pesanan3.contains("=")) {
                            String[] split4 = pesanan4.split("=");
                            nama4 = split4[0].trim();
                            qty4 = Integer.parseInt(split4[1].trim());
                            harga4 = menuRestoran.getHarga(nama4);
                        }
                    }
                }
            }
        }

        int total1 = harga1 * qty1;
        int total2 = harga2 * qty2;
        int total3 = harga3 * qty3;
        int total4 = harga4 * qty4;

        double subtotal = total1 + total2 + total3 + total4;

        System.out.println("\n============================================");
        System.out.println("              Struk Pembayaran");
        System.out.println("============================================");

        if (qty1 > 0) {
            System.out.println(nama1 + " x " + qty1 + " = Rp " + total1);
        }
        if (qty2 > 0) {
            System.out.println(nama2 + " x " + qty2 + " = Rp " + total2);
        }
        if (qty3 > 0) {
            System.out.println(nama3 + " x " + qty3 + " = Rp " + total3);
        }
        if (qty4 > 0) {
            System.out.println(nama4 + " x " + qty4 + " = Rp " + total4);
        }

        String minumanGratis = "";
        if (subtotal > 50000) {
            System.out.println("\n** PROMO SPESIAL **");
            System.out.println("Anda mendapatkan 1 minuman gratis!");
            System.out.println("Pilih minuman gratis dari menu minuman berikut:");
            menuRestoran.showDrinkOnly();
            System.out.println("Masukan nama minuman gratis: ");
            minumanGratis = input.nextLine();
        }
        if (minumanGratis.equalsIgnoreCase("Es Teh") ||
                minumanGratis.equalsIgnoreCase("Es Jeruk") ||
                minumanGratis.equalsIgnoreCase("Air Mineral") ||
                minumanGratis.equalsIgnoreCase("Kopi")) {
            System.out.println("Anda Memilih" + minumanGratis + " sebagai minuman gratis.");
        } else if (!minumanGratis.isEmpty()) {
            System.out.println(
                    "Maaf, Pilihan minuman gratis tidak valid. Tidak ada minuman gratis yang ditambahkan ke pesanan");
        }

        double pajak = subtotal * 0.10;
        int biayaLayanan = 20000;
        double total = subtotal + pajak + biayaLayanan;

        double diskon = 0;
        if (subtotal > 100000) {
            diskon = total * 0.10;
        }

        double grandTotal = total - diskon;

        System.out.println("\n============================================");
        System.out.println("             Rincian Pembayaran");
        System.out.println("============================================");
        System.out.println("Subtotal: Rp. " + subtotal);
        System.out.println("Pajak: Rp. " + pajak);
        System.out.println("Biaya Layanan: Rp. " + biayaLayanan);

        if (!minumanGratis.isEmpty()) {
            System.out.println("Minuman Gratis: " + minumanGratis);
        }

        if (diskon > 0) {
            System.out.println("Diskon (10%): Rp" + diskon);
        }

        System.out.println("\n============================================");
        System.out.println("Total Pembayaran: Rp " + grandTotal);
        System.out.println("============================================");
        System.out.println("Terimakasih telah mengunjungi restoran kami!\n");
        
        input.close();
        
    }
}
