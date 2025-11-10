import java.time.LocalDateTime;

/**
 * Kelas ini digunakan untuk menyimpan informasi alarm.
 */
public class alarm {
    private String pesan;
    private LocalDateTime waktu;

    /**
     * Membuat objek alarm baru.
     *
     * @param pesan pesan alarm
     * @param waktu waktu kapan alarm aktif
     */
    public alarm(String pesan, LocalDateTime waktu) {
        this.pesan = pesan;
        this.waktu = waktu;
    }

    /**
     * Mengecek apakah alarm sudah waktunya dijalankan.
     *
     * @return true jika waktu alarm sudah lewat, false jika belum
     */
    public boolean sudahSaatnya() {
        return LocalDateTime.now().isAfter(waktu);
    }

    /**
     * Menampilkan pesan alarm.
     */
    public void tampilkan() {
        System.out.println("🔔 alarm: " + pesan + " (" + waktu + ")");
    }
}
