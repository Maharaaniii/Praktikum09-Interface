package InterfaceLatihan;
public class SmartFridge extends Kulkas implements Audible{
    private int volume;

    public SmartFridge(int volume, int jumlahPintu, double Harga, String warna, String merk) {
        super(jumlahPintu, Harga, warna, merk);
        this.volume = volume;
    }

    @Override
    public void naikkanVolume(int increment) {
        volume += volume;
    }

    @Override
    public void turunkanVolume(int decrement) {
        volume += decrement;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
}
