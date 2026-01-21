package dao;

import config.Koneksi;
import model.Buku;
import java.sql.*;
import java.util.*;

public class BukuDAO {

    public void simpan(Buku b) {
        try {
            String sql = "INSERT INTO buku VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = Koneksi.getKoneksi().prepareStatement(sql);
            ps.setString(1, b.getId_buku());
            ps.setString(2, b.getJudul_buku());
            ps.setString(3, b.getPengarang());
            ps.setString(4, b.getPenerbit());
            ps.setInt(5, b.getTahun_terbit());
            ps.setInt(6, b.getStok());
            ps.setInt(7, b.getHarga());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void ubah(Buku b) {
        try {
            String sql = "UPDATE buku SET judul_buku=?, pengarang=?, penerbit=?, tahun_terbit=?, stok=?, harga=? WHERE id_buku=?";
            PreparedStatement ps = Koneksi.getKoneksi().prepareStatement(sql);
            ps.setString(1, b.getJudul_buku());
            ps.setString(2, b.getPengarang());
            ps.setString(3, b.getPenerbit());
            ps.setInt(4, b.getTahun_terbit());
            ps.setInt(5, b.getStok());
            ps.setInt(6, b.getHarga());
            ps.setString(7, b.getId_buku());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void hapus(String id) {
        try {
            String sql = "DELETE FROM buku WHERE id_buku=?";
            PreparedStatement ps = Koneksi.getKoneksi().prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public List<Buku> tampil() {
        List<Buku> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM buku";
            Statement st = Koneksi.getKoneksi().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Buku b = new Buku();
                b.setId_buku(rs.getString("id_buku"));
                b.setJudul_buku(rs.getString("judul_buku"));
                b.setPengarang(rs.getString("pengarang"));
                b.setPenerbit(rs.getString("penerbit"));
                b.setTahun_terbit(rs.getInt("tahun_terbit"));
                b.setStok(rs.getInt("stok"));
                b.setHarga(rs.getInt("harga"));
                list.add(b);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
    }
}
