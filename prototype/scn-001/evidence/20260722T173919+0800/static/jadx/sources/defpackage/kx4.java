package defpackage;

import java.io.IOException;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class kx4 {
    public static String a(wx4 wx4Var) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!(wx4Var instanceof yh5) || (wx4Var instanceof s35)) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("#");
                byte[] bArrB = yt4.b(wx4Var.b().a("DER"));
                int length = bArrB.length;
                char[] cArr = new char[length];
                for (int i = 0; i != length; i++) {
                    cArr[i] = (char) (bArrB[i] & 255);
                }
                sb.append(new String(cArr));
                stringBuffer.append(sb.toString());
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String strC = ((yh5) wx4Var).c();
            if (strC.length() > 0 && strC.charAt(0) == '#') {
                strC = "\\" + strC;
            }
            stringBuffer.append(strC);
        }
        int length2 = stringBuffer.length();
        int i2 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i2 != length2) {
            if (stringBuffer.charAt(i2) == ',' || stringBuffer.charAt(i2) == '\"' || stringBuffer.charAt(i2) == '\\' || stringBuffer.charAt(i2) == '+' || stringBuffer.charAt(i2) == '=' || stringBuffer.charAt(i2) == '<' || stringBuffer.charAt(i2) == '>' || stringBuffer.charAt(i2) == ';') {
                stringBuffer.insert(i2, "\\");
                i2++;
                length2++;
            }
            i2++;
        }
        if (stringBuffer.length() > 0) {
            for (int i3 = 0; stringBuffer.length() > i3 && stringBuffer.charAt(i3) == ' '; i3 += 2) {
                stringBuffer.insert(i3, "\\");
            }
        }
        for (int length3 = stringBuffer.length() - 1; length3 >= 0 && stringBuffer.charAt(length3) == ' '; length3--) {
            stringBuffer.insert(length3, '\\');
        }
        return stringBuffer.toString();
    }

    public static String b(String str) {
        String strA = lx4.a(str.trim());
        int i = 1;
        if (strA.length() > 0 && strA.charAt(0) == '#') {
            try {
                wx4 wx4VarF = vd5.f(yt4.a(strA.substring(1)));
                if (wx4VarF instanceof yh5) {
                    strA = lx4.a(((yh5) wx4VarF).c().trim());
                }
            } catch (IOException e) {
                throw new IllegalStateException("unknown encoding in name: " + e);
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strA.length() != 0) {
            char cCharAt = strA.charAt(0);
            stringBuffer.append(cCharAt);
            while (i < strA.length()) {
                char cCharAt2 = strA.charAt(i);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static void c(StringBuffer stringBuffer, qq4 qq4Var, Hashtable hashtable) {
        String str = (String) hashtable.get(qq4Var.f25672a);
        if (str != null) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(qq4Var.f25672a.f23871a);
        }
        stringBuffer.append('=');
        stringBuffer.append(a(qq4Var.f25673b));
    }

    public static void d(StringBuffer stringBuffer, vu4 vu4Var, Hashtable hashtable) {
        if (!vu4Var.i()) {
            c(stringBuffer, vu4Var.g(), hashtable);
            return;
        }
        qq4[] qq4VarArrH = vu4Var.h();
        boolean z = true;
        for (int i = 0; i != qq4VarArrH.length; i++) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append('+');
            }
            c(stringBuffer, qq4VarArrH[i], hashtable);
        }
    }

    public static boolean e(qq4 qq4Var, qq4 qq4Var2) {
        if (qq4Var == qq4Var2) {
            return true;
        }
        return qq4Var != null && qq4Var2 != null && qq4Var.f25672a.equals(qq4Var2.f25672a) && b(a(qq4Var.f25673b)).equals(b(a(qq4Var2.f25673b)));
    }
}
