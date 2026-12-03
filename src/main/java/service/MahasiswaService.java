package service;

import dao.MahasiswaDAO;
import model.MahasiswaModel;
import java.util.List;

/**
 *
 * @author HP
 */
public class MahasiswaService {
    private MahasiswaDAO mahasiswaDAO;

    // Constructor kosong wajib ada untuk Spring
    public MahasiswaService() {
    }

    // setter untuk dependency injection via spring
    public void setMahasiswaDAO(MahasiswaDAO mahasiswaDAO) {
        this.mahasiswaDAO = mahasiswaDAO;
    }

    public void simpan(MahasiswaModel mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<MahasiswaModel> getAll() {
        return mahasiswaDAO.getAll();
    }

    public void update(MahasiswaModel mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}