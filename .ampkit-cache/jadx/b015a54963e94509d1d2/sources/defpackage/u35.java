package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.bouncycastle.math.a;
import com.umeng.analytics.pro.bt;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class u35 extends pa5 {
    public static final Hashtable g;
    public static final Boolean h;
    public static final Boolean i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f26703a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f26704b = new Vector();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Vector f26705c = new Vector();
    public pe5 d;
    public boolean e;
    public int f;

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
        g = hashtable;
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        Hashtable hashtable4 = new Hashtable();
        h = new Boolean(true);
        i = new Boolean(false);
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
        hashtable2.put(lb5Var, "C");
        hashtable2.put(lb5Var2, "O");
        hashtable2.put(lb5Var3, "OU");
        hashtable2.put(lb5Var5, "CN");
        hashtable2.put(lb5Var8, "L");
        hashtable2.put(lb5Var9, "ST");
        hashtable2.put(lb5Var7, "STREET");
        hashtable2.put(lb5Var31, "DC");
        hashtable2.put(lb5Var32, "UID");
        hashtable3.put(lb5Var, "C");
        hashtable3.put(lb5Var2, "O");
        hashtable3.put(lb5Var3, "OU");
        hashtable3.put(lb5Var5, "CN");
        hashtable3.put(lb5Var8, "L");
        hashtable3.put(lb5Var9, "ST");
        hashtable3.put(lb5Var7, "STREET");
        hashtable4.put(bt.aD, lb5Var);
        hashtable4.put("o", lb5Var2);
        hashtable4.put("t", lb5Var4);
        hashtable4.put("ou", lb5Var3);
        hashtable4.put("cn", lb5Var5);
        hashtable4.put("l", lb5Var8);
        hashtable4.put("st", lb5Var9);
        hashtable4.put("sn", lb5Var6);
        hashtable4.put("serialnumber", lb5Var6);
        hashtable4.put("street", lb5Var7);
        hashtable4.put("emailaddress", lb5Var28);
        hashtable4.put("dc", lb5Var31);
        hashtable4.put("e", lb5Var28);
        hashtable4.put("uid", lb5Var32);
        hashtable4.put("surname", lb5Var10);
        hashtable4.put("givenname", lb5Var11);
        hashtable4.put("initials", lb5Var12);
        hashtable4.put("generation", lb5Var13);
        hashtable4.put("unstructuredaddress", lb5Var30);
        hashtable4.put("unstructuredname", lb5Var29);
        hashtable4.put("uniqueidentifier", lb5Var14);
        hashtable4.put("dn", lb5Var17);
        hashtable4.put("pseudonym", lb5Var18);
        hashtable4.put("postaladdress", lb5Var25);
        hashtable4.put("nameofbirth", lb5Var24);
        hashtable4.put("countryofcitizenship", lb5Var22);
        hashtable4.put("countryofresidence", lb5Var23);
        hashtable4.put("gender", lb5Var21);
        hashtable4.put("placeofbirth", lb5Var20);
        hashtable4.put("dateofbirth", lb5Var19);
        hashtable4.put("postalcode", lb5Var16);
        hashtable4.put("businesscategory", lb5Var15);
        hashtable4.put("telephonenumber", lb5Var26);
        hashtable4.put("name", lb5Var27);
    }

    public u35() {
    }

    public u35(pe5 pe5Var) {
        Vector vector;
        this.d = pe5Var;
        Enumeration enumerationO = pe5Var.o();
        while (enumerationO.hasMoreElements()) {
            xf5 xf5VarO = xf5.o(((wx4) enumerationO.nextElement()).b());
            int i2 = 0;
            while (i2 < xf5VarO.q()) {
                pe5 pe5VarN = pe5.n(xf5VarO.m(i2).b());
                if (pe5VarN.p() != 2) {
                    throw new IllegalArgumentException("badly sized pair");
                }
                this.f26703a.addElement(lb5.m(pe5VarN.m(0)));
                wx4 wx4VarM = pe5VarN.m(1);
                if (!(wx4VarM instanceof yh5) || (wx4VarM instanceof s35)) {
                    try {
                        this.f26704b.addElement("#" + f(yt4.b(wx4VarM.b().a("DER"))));
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("cannot encode value");
                    }
                } else {
                    String strC = ((yh5) wx4VarM).c();
                    if (strC.length() <= 0 || strC.charAt(0) != '#') {
                        vector = this.f26704b;
                    } else {
                        vector = this.f26704b;
                        strC = "\\" + strC;
                    }
                    vector.addElement(strC);
                }
                this.f26705c.addElement(i2 != 0 ? h : i);
                i2++;
            }
        }
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        if (this.d == null) {
            q25 q25Var = new q25();
            q25 q25Var2 = new q25();
            if (this.f26703a.size() != 0) {
                new Vector().addElement((lb5) this.f26703a.elementAt(0));
                throw null;
            }
            q25Var.f25443a.addElement(new bm5(q25Var2));
            this.d = new ak5(q25Var);
        }
        return this.d;
    }

    @Override // defpackage.pa5
    public boolean equals(Object obj) {
        u35 u35Var;
        int i2;
        int i3;
        int i4;
        boolean z;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u35) && !(obj instanceof pe5)) {
            return false;
        }
        if (b().equals(((wx4) obj).b())) {
            return true;
        }
        if (obj != null) {
            try {
                u35Var = obj instanceof u35 ? (u35) obj : obj instanceof fy4 ? new u35(pe5.n(((fy4) obj).b())) : new u35(pe5.n(obj));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        int size = this.f26703a.size();
        if (size != u35Var.f26703a.size()) {
            return false;
        }
        boolean[] zArr = new boolean[size];
        if (this.f26703a.elementAt(0).equals(u35Var.f26703a.elementAt(0))) {
            i3 = size;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = size - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            lb5 lb5Var = (lb5) this.f26703a.elementAt(i2);
            String str = (String) this.f26704b.elementAt(i2);
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                if (!zArr[i5] && lb5Var.equals((lb5) u35Var.f26703a.elementAt(i5))) {
                    String str2 = (String) u35Var.f26704b.elementAt(i5);
                    String strH = h(str);
                    String strH2 = h(str2);
                    if (strH.equals(strH2) || i(strH).equals(i(strH2))) {
                        zArr[i5] = true;
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (!z) {
                return false;
            }
            i2 += i4;
        }
        return true;
    }

    public final String f(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i2 = 0; i2 != length; i2++) {
            cArr[i2] = (char) (bArr[i2] & 255);
        }
        return new String(cArr);
    }

    public final void g(StringBuffer stringBuffer, Hashtable hashtable, lb5 lb5Var, String str) {
        String str2 = (String) hashtable.get(lb5Var);
        if (str2 != null) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append(lb5Var.f23871a);
        }
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (length < length2 && stringBuffer.charAt(length) == ' ') {
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                break;
            } else {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (length <= length2) {
            char cCharAt = stringBuffer.charAt(length);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        length++;
                        break;
                }
            }
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
    }

    public final String h(String str) {
        String strA = lx4.a(str.trim());
        if (strA.length() <= 0 || strA.charAt(0) != '#') {
            return strA;
        }
        try {
            wx4 wx4VarF = vd5.f(yt4.a(strA.substring(1)));
            return wx4VarF instanceof yh5 ? lx4.a(((yh5) wx4VarF).c().trim()) : strA;
        } catch (IOException e) {
            throw new IllegalStateException("unknown encoding in name: " + e);
        }
    }

    @Override // defpackage.pa5
    public int hashCode() {
        if (this.e) {
            return this.f;
        }
        this.e = true;
        for (int i2 = 0; i2 != this.f26703a.size(); i2++) {
            String strI = i(h((String) this.f26704b.elementAt(i2)));
            int iHashCode = this.f ^ this.f26703a.elementAt(i2).hashCode();
            this.f = iHashCode;
            this.f = strI.hashCode() ^ iHashCode;
        }
        return this.f;
    }

    public final String i(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i2 = 1;
            while (i2 < str.length()) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i2++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public String toString() {
        Hashtable hashtable = g;
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        for (int i2 = 0; i2 < this.f26703a.size(); i2++) {
            if (((Boolean) this.f26705c.elementAt(i2)).booleanValue()) {
                stringBuffer2.append('+');
                g(stringBuffer2, hashtable, (lb5) this.f26703a.elementAt(i2), (String) this.f26704b.elementAt(i2));
            } else {
                stringBuffer2 = new StringBuffer();
                g(stringBuffer2, hashtable, (lb5) this.f26703a.elementAt(i2), (String) this.f26704b.elementAt(i2));
                vector.addElement(stringBuffer2);
            }
        }
        boolean z = true;
        for (int i3 = 0; i3 < vector.size(); i3++) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append(',');
            }
            stringBuffer.append(vector.elementAt(i3).toString());
        }
        return stringBuffer.toString();
    }
}
