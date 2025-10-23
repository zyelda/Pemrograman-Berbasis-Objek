public abstract class Hewan{
    private String nama;
    private int jumKaki;
    private boolean bisaTerbang;
    public Hewan(String nama, int jumKaki, boolean bisaTerbang){
        this.nama = nama;
        this.jumKaki = jumKaki;
        this.bisaTerbang = bisaTerbang;
    }

    public void isHewan(){
        System.out.println(this.nama + " Adalah hewan...");
        System.out.println("Hewan ini memiliki " + this.jumKaki + " kaki");
        if (this.bisaTerbang){
            System.out.println("Hewan ini bisa terbang...");
        } else {
            System.out.println("Hewan ini tidak bisa terbang...");
        }
    }

    public abstract void bersuara();
}