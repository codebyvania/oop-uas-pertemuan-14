package klinik;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "data_treatment_klinik")
@NamedQueries({
    @NamedQuery(name = "DataTreatmentKlinik.findAll", query = "SELECT d FROM DataTreatmentKlinik d"),
    @NamedQuery(name = "DataTreatmentKlinik.findByIdTreatment", query = "SELECT d FROM DataTreatmentKlinik d WHERE d.idTreatment = :idTreatment"),
    @NamedQuery(name = "DataTreatmentKlinik.findByNamaTreatment", query = "SELECT d FROM DataTreatmentKlinik d WHERE d.namaTreatment = :namaTreatment"),
    @NamedQuery(name = "DataTreatmentKlinik.findByHargaTreatment", query = "SELECT d FROM DataTreatmentKlinik d WHERE d.hargaTreatment = :hargaTreatment"),
    @NamedQuery(name = "DataTreatmentKlinik.findByTanggalTreatment", query = "SELECT d FROM DataTreatmentKlinik d WHERE d.tanggalTreatment = :tanggalTreatment")
})
public class DataTreatmentKlinik implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "id_treatment")
    private String idTreatment;

    @Basic(optional = false)
    @Column(name = "nama_treatment")
    private String namaTreatment;

    @Basic(optional = false)
    @Column(name = "harga_treatment")
    private BigDecimal hargaTreatment; // ubah dari BigInteger ke BigDecimal

    @Basic(optional = false)
    @Column(name = "tanggal_treatment")
    @Temporal(TemporalType.DATE)
    private Date tanggalTreatment;

    @JoinColumn(name = "id_pasien", referencedColumnName = "id_pasien")
    @ManyToOne
    private DataPasienKlinik idPasien;

    public DataTreatmentKlinik() {
    }

    public DataTreatmentKlinik(String idTreatment) {
        this.idTreatment = idTreatment;
    }

    public DataTreatmentKlinik(String idTreatment, String namaTreatment, BigDecimal hargaTreatment, Date tanggalTreatment) {
        this.idTreatment = idTreatment;
        this.namaTreatment = namaTreatment;
        this.hargaTreatment = hargaTreatment;
        this.tanggalTreatment = tanggalTreatment;
    }

    public String getIdTreatment() {
        return idTreatment;
    }

    public void setIdTreatment(String idTreatment) {
        this.idTreatment = idTreatment;
    }

    public String getNamaTreatment() {
        return namaTreatment;
    }

    public void setNamaTreatment(String namaTreatment) {
        this.namaTreatment = namaTreatment;
    }

    public BigDecimal getHargaTreatment() {
        return hargaTreatment;
    }

    public void setHargaTreatment(BigDecimal hargaTreatment) {
        this.hargaTreatment = hargaTreatment;
    }

    public Date getTanggalTreatment() {
        return tanggalTreatment;
    }

    public void setTanggalTreatment(Date tanggalTreatment) {
        this.tanggalTreatment = tanggalTreatment;
    }

    public DataPasienKlinik getIdPasien() {
        return idPasien;
    }

    public void setIdPasien(DataPasienKlinik idPasien) {
        this.idPasien = idPasien;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTreatment != null ? idTreatment.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof DataTreatmentKlinik)) {
            return false;
        }
        DataTreatmentKlinik other = (DataTreatmentKlinik) object;
        return (this.idTreatment != null || other.idTreatment == null)
                && (this.idTreatment == null || this.idTreatment.equals(other.idTreatment));
    }

    @Override
    public String toString() {
        return "klinik.DataTreatmentKlinik[ idTreatment=" + idTreatment + " ]";
    }
}
