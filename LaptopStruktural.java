public class LaptopStruktural {

    public static void main(String[] args) {
        String merek1, merek2, merek3, merek4, merek5, merek6, merek7, merek8, merek9, merek10;
        int penyimpanan1, penyimpanan2, penyimpanan3, penyimpanan4, penyimpanan5, penyimpanan6, penyimpanan7, penyimpanan8, penyimpanan9, penyimpanan10;
        int harga1, harga2, harga3, harga4, harga5, harga6, harga7, harga8, harga9, harga10;

        merek1 = "Asus";
        penyimpanan1 = 512;
        harga1 = 8500000;

        merek2 = "Acer";
        penyimpanan2 = 1024;
        harga2 = 10500000;

        merek3 = "Lenovo";
        penyimpanan3 = 256;
        harga3 = 7000000;

        merek4 = "Hp";
        penyimpanan4 = 512;
        harga4 = 9000000;

        merek5 = "Dell";
        penyimpanan5 = 2048;
        harga5 = 15000000;

        merek6 = "Macbook";
        penyimpanan6 = 512;
        harga6 = 25000000;

        merek7 = "Samsung";
        penyimpanan7 = 512;
        harga7 = 10000000;

        merek8 = "MSI";
        penyimpanan8 = 1024;
        harga8 = 18000000;

        merek9 = "Razer";
        penyimpanan9 = 512;
        harga9 = 22000000;

        merek10 = "Axioo";
        penyimpanan10 = 256;
        harga10 = 5500000;


        nyalakanLaptop(merek1);
        System.out.println("Merek: " + merek1);
        System.out.println("Penyimpanan: " + penyimpanan1 + " GB");
        System.out.println("Harga: Rp " + harga1);
        matikanLaptop(merek1);

        System.out.println();

        nyalakanLaptop(merek2);
        System.out.println("Merek: " + merek2);
        System.out.println("Penyimpanan: " + penyimpanan2 + " GB");
        System.out.println("Harga: Rp " + harga2);
        matikanLaptop(merek2);

        System.out.println();

        nyalakanLaptop(merek3);
        System.out.println("Merek: " + merek3);
        System.out.println("Penyimpanan: " + penyimpanan3 + " GB");
        System.out.println("Harga: Rp " + harga3);
        matikanLaptop(merek3);

        System.out.println();

        nyalakanLaptop(merek4);
        System.out.println("Merek: " + merek4);
        System.out.println("Penyimpanan: " + penyimpanan4 + " GB");
        System.out.println("Harga: Rp " + harga4);
        matikanLaptop(merek4);

        System.out.println();

        nyalakanLaptop(merek5);
        System.out.println("Merek: " + merek5);
        System.out.println("Penyimpanan: " + penyimpanan5 + " GB");
        System.out.println("Harga: Rp " + harga5);
        matikanLaptop(merek5);

        System.out.println();

        nyalakanLaptop(merek6);
        System.out.println("Merek: " + merek6);
        System.out.println("Penyimpanan: " + penyimpanan6 + " GB");
        System.out.println("Harga: Rp " + harga6);
        matikanLaptop(merek6);

        System.out.println();

        nyalakanLaptop(merek7);
        System.out.println("Merek: " + merek7);
        System.out.println("Penyimpanan: " + penyimpanan7 + " GB");
        System.out.println("Harga: Rp " + harga7);
        matikanLaptop(merek7);

        System.out.println();

        nyalakanLaptop(merek8);
        System.out.println("Merek: " + merek8);
        System.out.println("Penyimpanan: " + penyimpanan8 + " GB");
        System.out.println("Harga: Rp " + harga8);
        matikanLaptop(merek8);

        System.out.println();
        
        nyalakanLaptop(merek9);
        System.out.println("Merek: " + merek9);
        System.out.println("Penyimpanan: " + penyimpanan9 + " GB");
        System.out.println("Harga: Rp " + harga9);
        matikanLaptop(merek9);

        System.out.println();

        nyalakanLaptop(merek10);
        System.out.println("Merek: " + merek10);
        System.out.println("Penyimpanan: " + penyimpanan10 + " GB");
        System.out.println("Harga: Rp " + harga10);
        matikanLaptop(merek10);
    }

    public static void nyalakanLaptop(String merek) {
        System.out.println("Laptop " + merek + " dinyalakan...");
    }

    public static void matikanLaptop(String merek) {
        System.out.println("Laptop " + merek + " dimatikan.");
    }
}