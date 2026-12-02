
public class RekeningTidakDitemukanException extends Exception {
    public RekeningTidakDitemukanException(String namaRekening) {
        super("Rekening tujuan '" + namaRekening + "' tidak ditemukan.");
    }
}
