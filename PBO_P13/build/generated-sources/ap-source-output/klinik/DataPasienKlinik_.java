package klinik;

import javax.annotation.processing.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import klinik.DataTreatmentKlinik;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-11-23T15:13:28", comments="EclipseLink-2.7.12.v20230209-rNA")
@StaticMetamodel(DataPasienKlinik.class)
public class DataPasienKlinik_ { 

    public static volatile SingularAttribute<DataPasienKlinik, String> idPasien;
    public static volatile SingularAttribute<DataPasienKlinik, String> nomorHp;
    public static volatile CollectionAttribute<DataPasienKlinik, DataTreatmentKlinik> dataTreatmentKlinikCollection;
    public static volatile SingularAttribute<DataPasienKlinik, String> namaPasien;
    public static volatile SingularAttribute<DataPasienKlinik, String> alamat;

}