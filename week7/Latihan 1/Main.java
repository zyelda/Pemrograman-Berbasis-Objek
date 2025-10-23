public class Main {
    public static void main(String[] args) {
        Burung kakatua = new Burung("kakatua", 2, true);
        Sapi rajoo = new Sapi("Sapi rajoo", 4, false);

        kakatua.isHewan();
        rajoo.isHewan();

        kakatua.bersuara();
        rajoo.bersuara();
    }
}
