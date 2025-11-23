/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package klinik;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author User
 */
@Entity
@Table(name = "data_pasien_klinik")
@NamedQueries({
    @NamedQuery(name = "DataPasienKlinik.findAll", query = "SELECT d FROM DataPasienKlinik d"),
    @NamedQuery(name = "DataPasienKlinik.findByIdPasien", query = "SELECT d FROM DataPasienKlinik d WHERE d.idPasien = :idPasien"),
    @NamedQuery(name = "DataPasienKlinik.findByNamaPasien", query = "SELECT d FROM DataPasienKlinik d WHERE d.namaPasien = :namaPasien"),
    @NamedQuery(name = "DataPasienKlinik.findByAlamat", query = "SELECT d FROM DataPasienKlinik d WHERE d.alamat = :alamat"),
    @NamedQuery(name = "DataPasienKlinik.findByNomorHp", query = "SELECT d FROM DataPasienKlinik d WHERE d.nomorHp = :nomorHp")})
public class DataPasienKlinik implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_pasien")
    private String idPasien;
    @Basic(optional = false)
    @Column(name = "nama_pasien")
    private String namaPasien;
    @Basic(optional = false)
    @Column(name = "alamat")
    private String alamat;
    @Basic(optional = false)
    @Column(name = "nomor_hp")
    private String nomorHp;
    @OneToMany(mappedBy = "idPasien")
    private Collection<DataTreatmentKlinik> dataTreatmentKlinikCollection;

    public DataPasienKlinik() {
    }

    public DataPasienKlinik(String idPasien) {
        this.idPasien = idPasien;
    }

    public DataPasienKlinik(String idPasien, String namaPasien, String alamat, String nomorHp) {
        this.idPasien = idPasien;
        this.namaPasien = namaPasien;
        this.alamat = alamat;
        this.nomorHp = nomorHp;
    }

    public String getIdPasien() {
        return idPasien;
    }

    public void setIdPasien(String idPasien) {
        this.idPasien = idPasien;
    }

    public String getNamaPasien() {
        return namaPasien;
    }

    public void setNamaPasien(String namaPasien) {
        this.namaPasien = namaPasien;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public void setNomorHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    public Collection<DataTreatmentKlinik> getDataTreatmentKlinikCollection() {
        return dataTreatmentKlinikCollection;
    }

    public void setDataTreatmentKlinikCollection(Collection<DataTreatmentKlinik> dataTreatmentKlinikCollection) {
        this.dataTreatmentKlinikCollection = dataTreatmentKlinikCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPasien != null ? idPasien.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DataPasienKlinik)) {
            return false;
        }
        DataPasienKlinik other = (DataPasienKlinik) object;
        if ((this.idPasien == null && other.idPasien != null) || (this.idPasien != null && !this.idPasien.equals(other.idPasien))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "klinik.DataPasienKlinik[ idPasien=" + idPasien + " ]";
    }
    
}
