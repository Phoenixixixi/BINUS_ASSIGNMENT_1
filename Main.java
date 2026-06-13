package assignment;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Mahasiswa[] mhs = new Mahasiswa[5];
        Scanner input = new Scanner(System.in);

        mhs[0] = new Mahasiswa("Freddie Mercury", "290267781", "Music And Art", 3.95);
        mhs[1] = new Mahasiswa("Brian May", "290267782", "Music And Art", 3.88);
        mhs[2] = new Mahasiswa("Roger Taylor", "290267783", "Music And Art", 3.76);
        mhs[3] = new Mahasiswa("John Deacon", "290267784", "Music And Art", 3.82);
        mhs[4] = new Mahasiswa("Adam Lambert", "290267785", "Music And Art", 3.91);


        //taampilkan data mahasiswa dengna for loop
        System.out.println("=== DATA MAHASISWA ===");
        for(Mahasiswa data : mhs){
            data.tampilkanInfo();
        }

        //USER INPUT NIM
        System.out.println("Masukkan nim Mahasiswa : ");
        String nim_check = input.nextLine();

        
        for (Mahasiswa data : mhs){
            if(nim_check.equals(data.nim)){
                System.out.println("Masukkan IPK Terbaru : ");
                double IPK = input.nextDouble();
                data.setIPK(IPK);
                System.out.println("IPK Berhasi Di update \n \n");

                System.out.println("<- DATA MAHASISWA YANG DIUPDATE -> ");

                data.tampilkanInfo();
                data.cekLulus();
                data.hitungPredikat();
            }
        }


       

        


    }
    
}
