package klinik;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import klinik.DataPasienKlinik;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-11-23T15:13:28", comments="EclipseLink-2.7.12.v20230209-rNA")
@StaticMetamodel(DataTreatmentKlinik.class)
public class DataTreatmentKlinik_ { 

    public static volatile SingularAttribute<DataTreatmentKlinik, DataPasienKlinik> idPasien;
    public static volatile SingularAttribute<DataTreatmentKlinik, String> idTreatment;
    public static volatile SingularAttribute<DataTreatmentKlinik, Date> tanggalTreatment;
    public static volatile SingularAttribute<DataTreatmentKlinik, BigDecimal> hargaTreatment;
    public static volatile SingularAttribute<DataTreatmentKlinik, String> namaTreatment;

}