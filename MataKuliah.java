public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    public MataKuliah (String kode, String nama , int sks){
        this.kode = kode;
        this.nama = nama;
        this.sks  = sks;
    }
    public String ambilkode (){
        return kode;
    }
    public String ambilnama (){
        return nama;
    }
    public int ambilsks (){
        return sks;
    }
}




