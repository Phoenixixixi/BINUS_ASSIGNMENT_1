package assignment;


public class Mahasiswa {
    String name;
    String nim;
    String jurusan;
    private double IPK;


    //CONSTRUCTOR
    public Mahasiswa(String name, String nim, String jurusan, double IPK){
        this.name = name;
        this.nim = nim;
        this.jurusan = jurusan;
        this.IPK = IPK;
    }


    //METHOD TAMPILKANINFO
    public void tampilkanInfo(){
        System.out.println("================");
        System.out.println("Nama : " + name);
        System.out.println("NIM : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK : " + IPK);

    }

    //METHOD GETTER DAN SETTER IPK
    public void getIPK(){
        System.out.println("IPK atas Nama : " + name + " : " + IPK );
    }

    public void setIPK(double IPK){
        this.IPK = IPK;
    }

    public void cekLulus(){
        if(this.IPK >= 3.00){
            System.out.println("LULUS");
        } else {
             System.out.println("TIDAK LULUS");
        }   
    }

    public void hitungPredikat(){
        if(this.IPK >= 3.75){
            System.out.println("dengan pujian");
        }
        else if(this.IPK < 3.75 && this.IPK >= 3.50 ){
             System.out.println("Sangat Memuaskan");
        }
        else if(this.IPK >= 3.00 && this.IPK < 3.50){
             System.out.println("Memuaskan");
        }
        else{
             System.out.println("Perlu Perbaikan");
        }
    }


    
}
