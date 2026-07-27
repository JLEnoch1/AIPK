package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.bouncycastle.math.a;
import com.umeng.analytics.pro.bt;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class tt4 extends po4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f26583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f26584c;
    public static final po4 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hashtable f26585a = po4.b(f26583b);

    static {
        lb5 lb5Var = new lb5("2.5.4.6");
        lb5 lb5Var2 = new lb5("2.5.4.10");
        lb5 lb5Var3 = new lb5("2.5.4.11");
        lb5 lb5Var4 = new lb5("2.5.4.12");
        lb5 lb5Var5 = new lb5("2.5.4.3");
        lb5 lb5Var6 = new lb5("2.5.4.5");
        lb5 lb5Var7 = new lb5("2.5.4.9");
        lb5 lb5Var8 = new lb5("2.5.4.7");
        lb5 lb5Var9 = new lb5("2.5.4.8");
        lb5 lb5Var10 = new lb5("2.5.4.4");
        lb5 lb5Var11 = new lb5("2.5.4.42");
        lb5 lb5Var12 = new lb5("2.5.4.43");
        lb5 lb5Var13 = new lb5("2.5.4.44");
        lb5 lb5Var14 = new lb5("2.5.4.45");
        lb5 lb5Var15 = new lb5("2.5.4.15");
        lb5 lb5Var16 = new lb5("2.5.4.17");
        lb5 lb5Var17 = new lb5("2.5.4.46");
        lb5 lb5Var18 = new lb5("2.5.4.65");
        lb5 lb5Var19 = new lb5("1.3.6.1.5.5.7.9.1");
        lb5 lb5Var20 = new lb5("1.3.6.1.5.5.7.9.2");
        lb5 lb5Var21 = new lb5("1.3.6.1.5.5.7.9.3");
        lb5 lb5Var22 = new lb5("1.3.6.1.5.5.7.9.4");
        lb5 lb5Var23 = new lb5("1.3.6.1.5.5.7.9.5");
        lb5 lb5Var24 = new lb5("1.3.36.8.3.14");
        lb5 lb5Var25 = new lb5("2.5.4.16");
        if (!lb5.r("2.5.4.54")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.54", " not an OID"));
        }
        lb5 lb5Var26 = q55.f25459a;
        lb5 lb5Var27 = q55.f25460b;
        lb5 lb5Var28 = jq4.g;
        lb5 lb5Var29 = jq4.h;
        lb5 lb5Var30 = jq4.i;
        lb5 lb5Var31 = new lb5("0.9.2342.19200300.100.1.25");
        lb5 lb5Var32 = new lb5("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        f26583b = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f26584c = hashtable2;
        hashtable.put(lb5Var, "C");
        hashtable.put(lb5Var2, "O");
        hashtable.put(lb5Var4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(lb5Var3, "OU");
        hashtable.put(lb5Var5, "CN");
        hashtable.put(lb5Var8, "L");
        hashtable.put(lb5Var9, "ST");
        hashtable.put(lb5Var6, "SERIALNUMBER");
        hashtable.put(lb5Var28, ExifInterface.LONGITUDE_EAST);
        hashtable.put(lb5Var31, "DC");
        hashtable.put(lb5Var32, "UID");
        hashtable.put(lb5Var7, "STREET");
        hashtable.put(lb5Var10, "SURNAME");
        hashtable.put(lb5Var11, "GIVENNAME");
        hashtable.put(lb5Var12, "INITIALS");
        hashtable.put(lb5Var13, "GENERATION");
        hashtable.put(lb5Var30, "unstructuredAddress");
        hashtable.put(lb5Var29, "unstructuredName");
        hashtable.put(lb5Var14, "UniqueIdentifier");
        hashtable.put(lb5Var17, "DN");
        hashtable.put(lb5Var18, "Pseudonym");
        hashtable.put(lb5Var25, "PostalAddress");
        hashtable.put(lb5Var24, "NameAtBirth");
        hashtable.put(lb5Var22, "CountryOfCitizenship");
        hashtable.put(lb5Var23, "CountryOfResidence");
        hashtable.put(lb5Var21, "Gender");
        hashtable.put(lb5Var20, "PlaceOfBirth");
        hashtable.put(lb5Var19, "DateOfBirth");
        hashtable.put(lb5Var16, "PostalCode");
        hashtable.put(lb5Var15, "BusinessCategory");
        hashtable.put(lb5Var26, "TelephoneNumber");
        hashtable.put(lb5Var27, "Name");
        hashtable2.put(bt.aD, lb5Var);
        hashtable2.put("o", lb5Var2);
        hashtable2.put("t", lb5Var4);
        hashtable2.put("ou", lb5Var3);
        hashtable2.put("cn", lb5Var5);
        hashtable2.put("l", lb5Var8);
        hashtable2.put("st", lb5Var9);
        hashtable2.put("sn", lb5Var6);
        hashtable2.put("serialnumber", lb5Var6);
        hashtable2.put("street", lb5Var7);
        hashtable2.put("emailaddress", lb5Var28);
        hashtable2.put("dc", lb5Var31);
        hashtable2.put("e", lb5Var28);
        hashtable2.put("uid", lb5Var32);
        hashtable2.put("surname", lb5Var10);
        hashtable2.put("givenname", lb5Var11);
        hashtable2.put("initials", lb5Var12);
        hashtable2.put("generation", lb5Var13);
        hashtable2.put("unstructuredaddress", lb5Var30);
        hashtable2.put("unstructuredname", lb5Var29);
        hashtable2.put("uniqueidentifier", lb5Var14);
        hashtable2.put("dn", lb5Var17);
        hashtable2.put("pseudonym", lb5Var18);
        hashtable2.put("postaladdress", lb5Var25);
        hashtable2.put("nameofbirth", lb5Var24);
        hashtable2.put("countryofcitizenship", lb5Var22);
        hashtable2.put("countryofresidence", lb5Var23);
        hashtable2.put("gender", lb5Var21);
        hashtable2.put("placeofbirth", lb5Var20);
        hashtable2.put("dateofbirth", lb5Var19);
        hashtable2.put("postalcode", lb5Var16);
        hashtable2.put("businesscategory", lb5Var15);
        hashtable2.put("telephonenumber", lb5Var26);
        hashtable2.put("name", lb5Var27);
        d = new tt4();
    }

    public tt4() {
        po4.b(f26584c);
    }

    @Override // defpackage.po4
    public String a(fy4 fy4Var) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        for (vu4 vu4Var : fy4Var.f()) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append(',');
            }
            kx4.d(stringBuffer, vu4Var, this.f26585a);
        }
        return stringBuffer.toString();
    }
}
