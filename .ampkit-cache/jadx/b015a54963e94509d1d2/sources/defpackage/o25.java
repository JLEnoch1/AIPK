package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.icinfo.util.Strings;
import com.umeng.analytics.pro.bt;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class o25 extends wd5 {
    public static final Hashtable g;
    public static final Boolean h;
    public static final Boolean i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f24712a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f24713b = new Vector();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Vector f24714c = new Vector();
    public xh5 d;
    public boolean e;
    public int f;

    static {
        me5 me5Var = new me5("2.5.4.6");
        me5 me5Var2 = new me5("2.5.4.10");
        me5 me5Var3 = new me5("2.5.4.11");
        me5 me5Var4 = new me5("2.5.4.12");
        me5 me5Var5 = new me5("2.5.4.3");
        me5 me5Var6 = new me5("2.5.4.5");
        me5 me5Var7 = new me5("2.5.4.9");
        me5 me5Var8 = new me5("2.5.4.7");
        me5 me5Var9 = new me5("2.5.4.8");
        me5 me5Var10 = new me5("2.5.4.4");
        me5 me5Var11 = new me5("2.5.4.42");
        me5 me5Var12 = new me5("2.5.4.43");
        me5 me5Var13 = new me5("2.5.4.44");
        me5 me5Var14 = new me5("2.5.4.45");
        me5 me5Var15 = new me5("2.5.4.15");
        me5 me5Var16 = new me5("2.5.4.17");
        me5 me5Var17 = new me5("2.5.4.46");
        me5 me5Var18 = new me5("2.5.4.65");
        me5 me5Var19 = new me5("1.3.6.1.5.5.7.9.1");
        me5 me5Var20 = new me5("1.3.6.1.5.5.7.9.2");
        me5 me5Var21 = new me5("1.3.6.1.5.5.7.9.3");
        me5 me5Var22 = new me5("1.3.6.1.5.5.7.9.4");
        me5 me5Var23 = new me5("1.3.6.1.5.5.7.9.5");
        me5 me5Var24 = new me5("1.3.36.8.3.14");
        me5 me5Var25 = new me5("2.5.4.16");
        new me5("2.5.4.54");
        me5 me5Var26 = r35.f25798a;
        me5 me5Var27 = r35.f25799b;
        me5 me5Var28 = ox4.i;
        me5 me5Var29 = ox4.j;
        me5 me5Var30 = ox4.k;
        me5 me5Var31 = new me5("0.9.2342.19200300.100.1.25");
        me5 me5Var32 = new me5("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        g = hashtable;
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        Hashtable hashtable4 = new Hashtable();
        h = new Boolean(true);
        i = new Boolean(false);
        hashtable.put(me5Var, "C");
        hashtable.put(me5Var2, "O");
        hashtable.put(me5Var4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(me5Var3, "OU");
        hashtable.put(me5Var5, "CN");
        hashtable.put(me5Var8, "L");
        hashtable.put(me5Var9, "ST");
        hashtable.put(me5Var6, "SERIALNUMBER");
        hashtable.put(me5Var28, ExifInterface.LONGITUDE_EAST);
        hashtable.put(me5Var31, "DC");
        hashtable.put(me5Var32, "UID");
        hashtable.put(me5Var7, "STREET");
        hashtable.put(me5Var10, "SURNAME");
        hashtable.put(me5Var11, "GIVENNAME");
        hashtable.put(me5Var12, "INITIALS");
        hashtable.put(me5Var13, "GENERATION");
        hashtable.put(me5Var30, "unstructuredAddress");
        hashtable.put(me5Var29, "unstructuredName");
        hashtable.put(me5Var14, "UniqueIdentifier");
        hashtable.put(me5Var17, "DN");
        hashtable.put(me5Var18, "Pseudonym");
        hashtable.put(me5Var25, "PostalAddress");
        hashtable.put(me5Var24, "NameAtBirth");
        hashtable.put(me5Var22, "CountryOfCitizenship");
        hashtable.put(me5Var23, "CountryOfResidence");
        hashtable.put(me5Var21, "Gender");
        hashtable.put(me5Var20, "PlaceOfBirth");
        hashtable.put(me5Var19, "DateOfBirth");
        hashtable.put(me5Var16, "PostalCode");
        hashtable.put(me5Var15, "BusinessCategory");
        hashtable.put(me5Var26, "TelephoneNumber");
        hashtable.put(me5Var27, "Name");
        hashtable2.put(me5Var, "C");
        hashtable2.put(me5Var2, "O");
        hashtable2.put(me5Var3, "OU");
        hashtable2.put(me5Var5, "CN");
        hashtable2.put(me5Var8, "L");
        hashtable2.put(me5Var9, "ST");
        hashtable2.put(me5Var7, "STREET");
        hashtable2.put(me5Var31, "DC");
        hashtable2.put(me5Var32, "UID");
        hashtable3.put(me5Var, "C");
        hashtable3.put(me5Var2, "O");
        hashtable3.put(me5Var3, "OU");
        hashtable3.put(me5Var5, "CN");
        hashtable3.put(me5Var8, "L");
        hashtable3.put(me5Var9, "ST");
        hashtable3.put(me5Var7, "STREET");
        hashtable4.put(bt.aD, me5Var);
        hashtable4.put("o", me5Var2);
        hashtable4.put("t", me5Var4);
        hashtable4.put("ou", me5Var3);
        hashtable4.put("cn", me5Var5);
        hashtable4.put("l", me5Var8);
        hashtable4.put("st", me5Var9);
        hashtable4.put("sn", me5Var6);
        hashtable4.put("serialnumber", me5Var6);
        hashtable4.put("street", me5Var7);
        hashtable4.put("emailaddress", me5Var28);
        hashtable4.put("dc", me5Var31);
        hashtable4.put("e", me5Var28);
        hashtable4.put("uid", me5Var32);
        hashtable4.put("surname", me5Var10);
        hashtable4.put("givenname", me5Var11);
        hashtable4.put("initials", me5Var12);
        hashtable4.put("generation", me5Var13);
        hashtable4.put("unstructuredaddress", me5Var30);
        hashtable4.put("unstructuredname", me5Var29);
        hashtable4.put("uniqueidentifier", me5Var14);
        hashtable4.put("dn", me5Var17);
        hashtable4.put("pseudonym", me5Var18);
        hashtable4.put("postaladdress", me5Var25);
        hashtable4.put("nameofbirth", me5Var24);
        hashtable4.put("countryofcitizenship", me5Var22);
        hashtable4.put("countryofresidence", me5Var23);
        hashtable4.put("gender", me5Var21);
        hashtable4.put("placeofbirth", me5Var20);
        hashtable4.put("dateofbirth", me5Var19);
        hashtable4.put("postalcode", me5Var16);
        hashtable4.put("businesscategory", me5Var15);
        hashtable4.put("telephonenumber", me5Var26);
        hashtable4.put("name", me5Var27);
    }

    public o25() {
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        if (this.d == null) {
            i75 i75Var = new i75();
            i75 i75Var2 = new i75();
            if (this.f24712a.size() != 0) {
                new Vector().addElement((me5) this.f24712a.elementAt(0));
                throw null;
            }
            i75Var.f22122a.addElement(new d55(i75Var2));
            this.d = new h25(i75Var);
        }
        return this.d;
    }

    @Override // defpackage.wd5
    public boolean equals(Object obj) {
        o25 o25Var;
        int i2;
        int i3;
        int i4;
        boolean z;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o25) && !(obj instanceof xh5)) {
            return false;
        }
        if (b().equals(((l65) obj).b())) {
            return true;
        }
        if (obj != null) {
            try {
                o25Var = obj instanceof o25 ? (o25) obj : obj instanceof px4 ? new o25(xh5.p(((px4) obj).b())) : new o25(xh5.p(obj));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        int size = this.f24712a.size();
        if (size != o25Var.f24712a.size()) {
            return false;
        }
        boolean[] zArr = new boolean[size];
        if (this.f24712a.elementAt(0).equals(o25Var.f24712a.elementAt(0))) {
            i3 = size;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = size - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            me5 me5Var = (me5) this.f24712a.elementAt(i2);
            String str = (String) this.f24713b.elementAt(i2);
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                if (!zArr[i5] && me5Var.equals((me5) o25Var.f24712a.elementAt(i5))) {
                    String str2 = (String) o25Var.f24713b.elementAt(i5);
                    String strJ = j(str);
                    String strJ2 = j(str2);
                    if (strJ.equals(strJ2) || k(strJ).equals(k(strJ2))) {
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

    @Override // defpackage.wd5
    public int hashCode() {
        if (this.e) {
            return this.f;
        }
        this.e = true;
        for (int i2 = 0; i2 != this.f24712a.size(); i2++) {
            String strK = k(j((String) this.f24713b.elementAt(i2)));
            int iHashCode = this.f ^ this.f24712a.elementAt(i2).hashCode();
            this.f = iHashCode;
            this.f = strK.hashCode() ^ iHashCode;
        }
        return this.f;
    }

    public final void i(StringBuffer stringBuffer, Hashtable hashtable, me5 me5Var, String str) {
        String str2 = (String) hashtable.get(me5Var);
        if (str2 != null) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append(me5Var.f24209a);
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

    public final String j(String str) {
        String strD = Strings.d(str.trim());
        if (strD.length() <= 0 || strD.charAt(0) != '#') {
            return strD;
        }
        try {
            l65 l65VarF = bh5.f(eu4.a(strD.substring(1)));
            return l65VarF instanceof em5 ? Strings.d(((em5) l65VarF).c().trim()) : strD;
        } catch (IOException e) {
            throw new IllegalStateException("unknown encoding in name: " + e);
        }
    }

    public final String k(String str) {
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
        for (int i2 = 0; i2 < this.f24712a.size(); i2++) {
            if (((Boolean) this.f24714c.elementAt(i2)).booleanValue()) {
                stringBuffer2.append('+');
                i(stringBuffer2, hashtable, (me5) this.f24712a.elementAt(i2), (String) this.f24713b.elementAt(i2));
            } else {
                stringBuffer2 = new StringBuffer();
                i(stringBuffer2, hashtable, (me5) this.f24712a.elementAt(i2), (String) this.f24713b.elementAt(i2));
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

    public o25(xh5 xh5Var) {
        this.d = xh5Var;
        Enumeration enumerationS = xh5Var.s();
        while (enumerationS.hasMoreElements()) {
            tj5 tj5VarS = tj5.s(((l65) enumerationS.nextElement()).b());
            int i2 = 0;
            while (i2 < tj5VarS.size()) {
                xh5 xh5VarP = xh5.p(tj5VarS.o(i2).b());
                if (xh5VarP.size() == 2) {
                    this.f24712a.addElement(me5.o(xh5VarP.o(0)));
                    l65 l65VarO = xh5VarP.o(1);
                    if ((l65VarO instanceof em5) && !(l65VarO instanceof ib5)) {
                        String strC = ((em5) l65VarO).c();
                        if (strC.length() > 0 && strC.charAt(0) == '#') {
                            this.f24713b.addElement("\\" + strC);
                        } else {
                            this.f24713b.addElement(strC);
                        }
                    } else {
                        try {
                            this.f24713b.addElement("#" + f(eu4.b(l65VarO.b().a("DER"))));
                        } catch (IOException unused) {
                            throw new IllegalArgumentException("cannot encode value");
                        }
                    }
                    this.f24714c.addElement(i2 != 0 ? h : i);
                    i2++;
                } else {
                    throw new IllegalArgumentException("badly sized pair");
                }
            }
        }
    }
}
